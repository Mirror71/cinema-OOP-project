package com.cinema.domain.booking;

import com.cinema.common.Money;
import com.cinema.domain.seat.Seat;

/**
 * One ticket = one seat at the price that was paid for it.
 *
 * <p>OOP concepts: <b>Composition</b> (a ticket "has a" {@link Seat}) and
 * <b>encapsulation</b> (the price is captured at purchase time and never changes,
 * even if the seat's base price is edited later).</p>
 */
public class Ticket {

    private final Seat seat;
    private final Money pricePaid;

    public Ticket(Seat seat, Money pricePaid) {
        this.seat = seat;
        this.pricePaid = pricePaid;
    }

    public Seat getSeat() {
        return seat;
    }

    public Money getPricePaid() {
        return pricePaid;
    }

    public String seatLabel() {
        return seat.label();
    }
}
