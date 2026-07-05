package com.cinema.service;

/**
 * Thrown when a booking cannot be completed (seat taken, too many seats, ...).
 *
 * <p>OOP concept: <b>custom exception</b> via <b>inheritance</b> from
 * {@link RuntimeException}. It lets the booking rules report a clear, specific
 * error that the web layer can turn into a friendly message.</p>
 */
public class BookingException extends RuntimeException {

    public BookingException(String message) {
        super(message);
    }
}
