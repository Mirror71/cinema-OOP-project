package com.cinema.domain.booking;

import com.cinema.common.Identifiable;
import com.cinema.common.Money;
import com.cinema.domain.Screening;
import com.cinema.domain.user.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * A confirmed reservation made by a {@link User} for one {@link Screening}.
 *
 * <p>OOP concepts:</p>
 * <ul>
 *   <li><b>Aggregate / Composition</b> &mdash; a booking owns a list of {@link Ticket}s.</li>
 *   <li><b>Encapsulation</b> &mdash; the ticket list is private and exposed read-only;
 *       outsiders cannot secretly add tickets and skip the total.</li>
 *   <li><b>Polymorphism (via Money)</b> &mdash; {@link #total()} just sums tickets without
 *       caring which seat type each one is.</li>
 * </ul>
 */
public class Booking implements Identifiable<Long> {

    private Long id;
    private final User customer;
    private final Screening screening;
    private final List<Ticket> tickets = new ArrayList<>();
    private final LocalDateTime createdAt;
    private BookingStatus status;

    public Booking(User customer, Screening screening) {
        this.customer = customer;
        this.screening = screening;
        this.createdAt = LocalDateTime.now();
        this.status = BookingStatus.CONFIRMED;
    }

    public void addTicket(Ticket ticket) {
        // Tickets are created by the BookingService, which enforces the rules
        // (seat available -> mark booked -> price it) before calling this.
        tickets.add(ticket);
    }

    /** Sum of every ticket price. Starts from {@code Money.ZERO} and folds. */
    public Money total() {
        Money sum = Money.ZERO;
        for (Ticket ticket : tickets) {
            sum = sum.plus(ticket.getPricePaid());
        }
        return sum;
    }

    public void cancel() {
        if (status == BookingStatus.CANCELLED) {
            return;
        }
        // free the seats again so others can book them
        tickets.forEach(ticket -> ticket.getSeat().release());
        status = BookingStatus.CANCELLED;
    }

    public List<Ticket> getTickets() {
        return List.copyOf(tickets); // defensive copy: callers cannot mutate our list
    }

    public int ticketCount() {
        return tickets.size();
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public User getCustomer() {
        return customer;
    }

    public Screening getScreening() {
        return screening;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public BookingStatus getStatus() {
        return status;
    }
}
