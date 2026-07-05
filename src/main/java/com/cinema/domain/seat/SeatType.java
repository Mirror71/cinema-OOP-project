package com.cinema.domain.seat;

import com.cinema.common.Money;

/**
 * The catalogue of seat categories.
 *
 * <p>OOP concept: <b>Enum</b> (a fixed set of typed constants). Each constant
 * carries its own data &mdash; a display name and a base price &mdash; which keeps all the
 * "what does this category cost" knowledge in one place.</p>
 */
public enum SeatType {

    STANDARD("Standard", Money.of(9.00)),
    VIP("VIP", Money.of(15.00)),
    PREMIUM("Premium", Money.of(22.00));

    private final String displayName;
    private final Money basePrice;

    SeatType(String displayName, Money basePrice) {
        this.displayName = displayName;
        this.basePrice = basePrice;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Money getBasePrice() {
        return basePrice;
    }
}
