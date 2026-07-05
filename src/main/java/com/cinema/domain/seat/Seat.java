package com.cinema.domain.seat;

import com.cinema.common.Money;

/**
 * Base type for every seat in a hall.
 *
 * <p>This is the heart of the OOP demonstration:</p>
 * <ul>
 *   <li><b>Abstraction</b> &mdash; {@code Seat} is {@code abstract}; you can never create a
 *       "plain seat", only a concrete kind (Standard / Vip / Premium).</li>
 *   <li><b>Inheritance</b> &mdash; the subclasses reuse the row/number/booked logic here.</li>
 *   <li><b>Polymorphism</b> &mdash; {@link #basePrice()} and {@link #type()} are abstract, so
 *       each subclass answers them differently. Calling {@code seat.basePrice()} runs
 *       the right version automatically, without any {@code if}/{@code switch}.</li>
 *   <li><b>Encapsulation</b> &mdash; {@code booked} is private; it can only change through
 *       {@link #book()} / {@link #release()}, which protect the rules.</li>
 * </ul>
 */
public abstract class Seat {

    private final int row;       // e.g. row 3
    private final int number;    // e.g. seat 7
    private boolean booked;

    protected Seat(int row, int number) {
        if (row <= 0 || number <= 0) {
            throw new IllegalArgumentException("Seat row/number must be positive");
        }
        this.row = row;
        this.number = number;
        this.booked = false;
    }

    /** Each seat kind sets its own base price &mdash; <b>polymorphism</b>. */
    public abstract Money basePrice();

    /** Each seat kind reports its category &mdash; <b>polymorphism</b>. */
    public abstract SeatType type();

    /** A human label like {@code "R3-7"}. */
    public String label() {
        return "R" + row + "-" + number;
    }

    public void book() {
        if (booked) {
            throw new IllegalStateException("Seat " + label() + " is already booked");
        }
        booked = true;
    }

    public void release() {
        booked = false;
    }

    public boolean isBooked() {
        return booked;
    }

    public int getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }
}
