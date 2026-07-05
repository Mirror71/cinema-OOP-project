package com.cinema.notification;

import com.cinema.domain.booking.Booking;

/**
 * <b>Observer</b> design pattern (the "observer" side).
 *
 * <p>Anything that wants to react when a booking is confirmed implements this
 * interface and registers itself. The booking code then notifies all observers
 * without knowing or caring who they are &mdash; it could be an email sender, a logger,
 * an SMS gateway, etc.</p>
 *
 * <p>OOP concepts: <b>Interface</b>, <b>Observer pattern</b>, <b>loose coupling</b>.</p>
 */
public interface BookingObserver {

    void onBookingConfirmed(Booking booking);
}
