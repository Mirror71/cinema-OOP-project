package com.cinema.domain.seat;

import com.cinema.common.Money;

/**
 * A premium recliner seat. Most expensive category. To show that subclasses can
 * also <i>add their own behaviour</i>, a premium seat reports whether it reclines.
 *
 * <p>OOP concept: <b>Inheritance</b> + <b>Polymorphism</b> (and extending the base
 * with extra state/behaviour beyond what {@link Seat} defines).</p>
 */
public class PremiumSeat extends Seat {

    private final boolean recliner;

    public PremiumSeat(int row, int number) {
        this(row, number, true);
    }

    public PremiumSeat(int row, int number, boolean recliner) {
        super(row, number);
        this.recliner = recliner;
    }

    public boolean isRecliner() {
        return recliner;
    }

    @Override
    public Money basePrice() {
        return SeatType.PREMIUM.getBasePrice();
    }

    @Override
    public SeatType type() {
        return SeatType.PREMIUM;
    }
}
