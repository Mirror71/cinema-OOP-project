package com.cinema.domain;

import com.cinema.common.Identifiable;
import com.cinema.common.Money;
import com.cinema.domain.pricing.PricingStrategy;
import com.cinema.domain.seat.Seat;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * One showing of a {@link Movie} in a {@link Hall} at a given time.
 *
 * <p>OOP concepts:</p>
 * <ul>
 *   <li><b>Composition</b> &mdash; a screening "has a" movie, a hall, its own list of
 *       {@link Seat}s, and a {@link PricingStrategy}.</li>
 *   <li><b>Strategy delegation</b> &mdash; {@link #priceFor(Seat)} does not contain any
 *       pricing maths; it delegates to whichever strategy was injected. Swap the
 *       strategy and the price changes with zero edits here.</li>
 *   <li><b>Encapsulation</b> &mdash; the seat list is owned by the screening; callers can
 *       only reach seats through controlled methods.</li>
 * </ul>
 */
public class Screening implements Identifiable<Long> {

    private Long id;
    private final Movie movie;
    private final Hall hall;
    private final LocalDateTime startsAt;
    private final List<Seat> seats;
    private final PricingStrategy pricingStrategy;

    public Screening(Movie movie, Hall hall, LocalDateTime startsAt,
                     PricingStrategy pricingStrategy) {
        this.movie = movie;
        this.hall = hall;
        this.startsAt = startsAt;
        this.pricingStrategy = pricingStrategy;
        this.seats = hall.buildSeatLayout(); // each screening gets its own fresh seats
    }

    /** Price of a seat for THIS screening, decided by the pricing strategy. */
    public Money priceFor(Seat seat) {
        return pricingStrategy.priceFor(seat);
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public List<Seat> availableSeats() {
        return seats.stream().filter(s -> !s.isBooked()).toList();
    }

    public Optional<Seat> findSeat(String label) {
        return seats.stream().filter(s -> s.label().equals(label)).findFirst();
    }

    public long availableCount() {
        return seats.stream().filter(s -> !s.isBooked()).count();
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Hall getHall() {
        return hall;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public PricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }
}
