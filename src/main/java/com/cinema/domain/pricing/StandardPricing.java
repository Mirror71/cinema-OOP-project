package com.cinema.domain.pricing;

import com.cinema.common.Money;
import com.cinema.domain.seat.Seat;

/**
 * The everyday strategy: the customer simply pays the seat's base price.
 *
 * <p>OOP concept: a concrete <b>Strategy</b>.</p>
 */
public class StandardPricing implements PricingStrategy {

    @Override
    public Money priceFor(Seat seat) {
        return seat.basePrice();
    }

    @Override
    public String description() {
        return "Standard pricing";
    }
}
