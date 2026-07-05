package com.cinema.domain.seat;

import com.cinema.common.Money;

/**
 * A normal seat. Cheapest category.
 *
 * <p>OOP concept: <b>Inheritance</b> + <b>Polymorphism</b>. It reuses all the seat
 * behaviour from {@link Seat} and only supplies its own price and type.</p>
 */
public class StandardSeat extends Seat {

    public StandardSeat(int row, int number) {
        super(row, number);
    }

    @Override
    public Money basePrice() {
        return SeatType.STANDARD.getBasePrice();
    }

    @Override
    public SeatType type() {
        return SeatType.STANDARD;
    }
}
