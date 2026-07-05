package com.cinema.domain.pricing;

import com.cinema.common.Money;
import com.cinema.domain.seat.Seat;

/**
 * <b>Strategy</b> design pattern.
 *
 * <p>"How do we price a seat?" is a behaviour that can vary (normal day, weekend
 * surcharge, student discount, ...). Each variation is its own class implementing
 * this interface, and a {@code Screening} can be given whichever strategy applies.
 * Swapping pricing rules then needs <b>no change</b> to the booking logic.</p>
 *
 * <p>OOP concepts: <b>Interface</b>, <b>Strategy pattern</b>, <b>polymorphism</b>, and
 * the <b>Open/Closed Principle</b>.</p>
 */
public interface PricingStrategy {

    /** Final price for a single seat under this strategy. */
    Money priceFor(Seat seat);

    /** A short label shown in the UI, e.g. "Weekend (+20%)". */
    String description();
}
