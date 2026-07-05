package com.cinema.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * An immutable <b>value object</b> representing an amount of money.
 *
 * <p>OOP concepts demonstrated here:</p>
 * <ul>
 *   <li><b>Encapsulation</b> &mdash; the raw {@link BigDecimal} is private and can
 *       never be in an invalid state (negative, wrong scale, ...).</li>
 *   <li><b>Immutability</b> &mdash; every operation returns a <i>new</i> {@code Money}
 *       instead of mutating this one, so a price can be shared safely.</li>
 *   <li><b>Value semantics</b> &mdash; two {@code Money} objects are "equal" when their
 *       amounts are equal, not when they are the same object in memory.</li>
 * </ul>
 */
public final class Money {

    public static final Money ZERO = new Money(BigDecimal.ZERO);

    private final BigDecimal amount;

    private Money(BigDecimal amount) {
        // Always store with 2 decimals so 9.5 and 9.50 are the same value.
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    /** Factory method &mdash; reads better than a constructor: {@code Money.of(9.5)}. */
    public static Money of(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Money cannot be negative: " + value);
        }
        return new Money(BigDecimal.valueOf(value));
    }

    public Money plus(Money other) {
        return new Money(this.amount.add(other.amount));
    }

    public Money times(int factor) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(factor)));
    }

    /** Apply a percentage discount, e.g. {@code price.percentOff(20)} removes 20%. */
    public Money percentOff(double percent) {
        BigDecimal keep = BigDecimal.valueOf(100 - percent).divide(BigDecimal.valueOf(100));
        return new Money(this.amount.multiply(keep));
    }

    /** Add a percentage surcharge, e.g. {@code price.percentMore(20)} adds 20%. */
    public Money percentMore(double percent) {
        BigDecimal factor = BigDecimal.valueOf(100 + percent).divide(BigDecimal.valueOf(100));
        return new Money(this.amount.multiply(factor));
    }

    public double asDouble() {
        return amount.doubleValue();
    }

    public String format() {
        return "$" + amount.toPlainString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money money)) return false;
        return amount.compareTo(money.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros());
    }

    @Override
    public String toString() {
        return format();
    }
}
