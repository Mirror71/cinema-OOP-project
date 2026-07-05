package com.cinema.notification;

import com.cinema.domain.booking.Booking;
import org.springframework.stereotype.Component;

/**
 * A concrete {@link BookingObserver} that "emails" the customer a confirmation.
 * For this school project it just prints to the console, but the booking code
 * cannot tell the difference &mdash; that is the point of the Observer pattern.
 *
 * <p>OOP concept: a concrete <b>Observer</b>.</p>
 */
@Component
public class ConsoleEmailObserver implements BookingObserver {

    @Override
    public void onBookingConfirmed(Booking booking) {
        System.out.printf(
                "[EMAIL] To %s <%s>: Booking #%d confirmed for \"%s\" - %d seat(s), total %s%n",
                booking.getCustomer().getName(),
                booking.getCustomer().getEmail(),
                booking.getId(),
                booking.getScreening().getMovie().getTitle(),
                booking.ticketCount(),
                booking.total().format());
    }
}
