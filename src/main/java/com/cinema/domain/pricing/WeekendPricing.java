package com.cinema.domain.pricing;

import com.cinema.common.Money;
import com.cinema.domain.seat.Seat;

/**
 * Weekend strategy: adds a configurable surcharge on top of the base price.
 *
 * <p>OOP concept: another concrete <b>Strategy</b>. Because both this and
 * {@link StandardPricing} share the same interface, a {@code Screening} can hold
 * either one in a single {@code PricingStrategy} field.</p>
 */
public class WeekendPricing implements PricingStrategy {

    private final double surchargePercent;

    public WeekendPricing(double surchargePercent) {
        this.surchargePercent = surchargePercent;
    }

    @Override
    public Money priceFor(Seat seat) {
        // base + surcharge%, e.g. +20% => base * 1.20
        return seat.basePrice().percentMore(surchargePercent);
    }

    @Override
    public String description() {
        return "Weekend (+" + (int) surchargePercent + "%)";
    }
}
