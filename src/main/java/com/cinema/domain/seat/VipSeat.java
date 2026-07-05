package com.cinema.domain.seat;

import com.cinema.common.Money;

/**
 * A VIP seat (better location / wider). Mid-tier price.
 *
 * <p>OOP concept: <b>Inheritance</b> + <b>Polymorphism</b>.</p>
 */
public class VipSeat extends Seat {

    public VipSeat(int row, int number) {
        super(row, number);
    }

    @Override
    public Money basePrice() {
        return SeatType.VIP.getBasePrice();
    }

    @Override
    public SeatType type() {
        return SeatType.VIP;
    }
}
