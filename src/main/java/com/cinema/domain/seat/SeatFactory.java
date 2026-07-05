package com.cinema.domain.seat;

/**
 * <b>Factory</b> design pattern.
 *
 * <p>Instead of scattering {@code new StandardSeat(...)} / {@code new VipSeat(...)}
 * all over the code, the decision "which concrete seat class to build" lives in
 * this one place. Callers just say <i>what kind</i> they want and get back a
 * {@link Seat}; they never depend on the concrete classes.</p>
 *
 * <p>OOP concepts: <b>Factory pattern</b>, <b>polymorphic creation</b>, and the
 * <b>Open/Closed Principle</b> &mdash; to add a new seat kind you add one {@code case}
 * here, the rest of the program stays untouched.</p>
 */
public final class SeatFactory {

    private SeatFactory() {
        // utility class: never instantiated
    }

    public static Seat create(SeatType type, int row, int number) {
        return switch (type) {
            case STANDARD -> new StandardSeat(row, number);
            case VIP      -> new VipSeat(row, number);
            case PREMIUM  -> new PremiumSeat(row, number);
        };
    }
}
