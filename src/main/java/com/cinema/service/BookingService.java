package com.cinema.service;

import com.cinema.config.CinemaSettings;
import com.cinema.domain.Screening;
import com.cinema.domain.booking.Booking;
import com.cinema.domain.booking.Ticket;
import com.cinema.domain.seat.Seat;
import com.cinema.domain.user.User;
import com.cinema.notification.BookingNotifier;
import com.cinema.repository.BookingRepository;
import com.cinema.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * The core use case: turning a seat selection into a confirmed {@link Booking}.
 *
 * <p>This one method ties together almost every pattern in the project:</p>
 * <ul>
 *   <li><b>Singleton</b> &mdash; reads the max-seats rule from {@link CinemaSettings}.</li>
 *   <li><b>Strategy</b> &mdash; gets each seat's price from the screening's pricing strategy.</li>
 *   <li><b>Observer</b> &mdash; publishes the confirmed booking to all notifiers.</li>
 *   <li><b>Repository</b> &mdash; loads the user, saves the booking.</li>
 *   <li><b>Encapsulation</b> &mdash; seats are booked through their own {@code book()} method.</li>
 * </ul>
 */
@Service
public class BookingService {

    private final BookingRepository bookings;
    private final UserRepository users;
    private final BookingNotifier notifier;

    public BookingService(BookingRepository bookings,
                          UserRepository users,
                          BookingNotifier notifier) {
        this.bookings = bookings;
        this.users = users;
        this.notifier = notifier;
    }

    /**
     * Book the given seats of a screening for a user.
     *
     * @param screening   the showing to book
     * @param userId      who is booking
     * @param seatLabels  seat labels like {@code "R3-7"}
     * @return the confirmed, saved booking
     * @throws BookingException if the rules are violated (too many / unknown / taken seats)
     */
    public Booking book(Screening screening, Long userId, List<String> seatLabels) {
        User customer = users.findById(userId)
                .orElseThrow(() -> new BookingException("User not found: " + userId));

        validateRequest(seatLabels);

        // 1) Resolve every label to a real, still-available seat BEFORE booking any,
        //    so we never end up half-booked.
        List<Seat> chosen = resolveAvailableSeats(screening, seatLabels);

        // 2) Now commit: mark each seat booked and build its ticket at the strategy price.
        Booking booking = new Booking(customer, screening);
        for (Seat seat : chosen) {
            seat.book(); // encapsulated state change
            booking.addTicket(new Ticket(seat, screening.priceFor(seat))); // Strategy price
        }

        Booking saved = bookings.save(booking);   // Repository
        notifier.publishConfirmed(saved);         // Observer
        return saved;
    }

    private void validateRequest(List<String> seatLabels) {
        if (seatLabels == null || seatLabels.isEmpty()) {
            throw new BookingException("Please select at least one seat");
        }
        int max = CinemaSettings.getInstance().getMaxSeatsPerBooking(); // Singleton
        if (seatLabels.size() > max) {
            throw new BookingException("You can book at most " + max + " seats at once");
        }
        if (seatLabels.size() != seatLabels.stream().distinct().count()) {
            throw new BookingException("Duplicate seat in selection");
        }
    }

    private List<Seat> resolveAvailableSeats(Screening screening, List<String> seatLabels) {
        List<Seat> chosen = new ArrayList<>();
        for (String label : seatLabels) {
            Seat seat = screening.findSeat(label)
                    .orElseThrow(() -> new BookingException("Unknown seat: " + label));
            if (seat.isBooked()) {
                throw new BookingException("Seat " + label + " is already taken");
            }
            chosen.add(seat);
        }
        return chosen;
    }

    public List<Booking> allBookings() {
        return bookings.findAll();
    }

    public Booking getBooking(Long id) {
        return bookings.findById(id)
                .orElseThrow(() -> new BookingException("Booking not found: " + id));
    }
}
