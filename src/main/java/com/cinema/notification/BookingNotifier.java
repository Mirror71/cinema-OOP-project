package com.cinema.notification;

import com.cinema.domain.booking.Booking;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * <b>Observer</b> design pattern (the "subject" side).
 *
 * <p>Keeps the list of registered {@link BookingObserver}s and, whenever a booking
 * is confirmed, calls every one of them. The {@code BookingService} owns one of
 * these and simply calls {@link #publishConfirmed(Booking)}; it has no idea how
 * many observers exist or what they do.</p>
 *
 * <p>Spring auto-collects every {@code BookingObserver} bean and hands them to the
 * constructor, so adding a new notifier is as easy as creating a new
 * {@code @Component} class &mdash; <b>Open/Closed Principle</b>.</p>
 */
@Component
public class BookingNotifier {

    private final List<BookingObserver> observers = new CopyOnWriteArrayList<>();

    public BookingNotifier(List<BookingObserver> observers) {
        this.observers.addAll(observers);
    }

    public void register(BookingObserver observer) {
        observers.add(observer);
    }

    public void publishConfirmed(Booking booking) {
        for (BookingObserver observer : observers) {
            observer.onBookingConfirmed(booking);
        }
    }
}
