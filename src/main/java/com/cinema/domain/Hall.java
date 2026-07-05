package com.cinema.domain;

import com.cinema.common.Identifiable;
import com.cinema.domain.seat.Seat;
import com.cinema.domain.seat.SeatFactory;
import com.cinema.domain.seat.SeatType;

import java.util.ArrayList;
import java.util.List;

/**
 * A physical auditorium with a fixed seat layout.
 *
 * <p>OOP concept: <b>Composition</b> ("has-a"). A {@code Hall} is built <i>out of</i>
 * many {@link Seat} objects. It also uses the {@link SeatFactory} to create them,
 * keeping seat-construction knowledge out of this class.</p>
 *
 * <p>Note: a {@code Hall} only describes the room. The seats that customers actually
 * book belong to a {@link Screening} (each showing gets its own fresh copy of the
 * layout), so the same room can host many showings without their bookings clashing.</p>
 */
public class Hall implements Identifiable<Long> {

    private Long id;
    private final String name;
    private final int rows;
    private final int seatsPerRow;

    public Hall(String name, int rows, int seatsPerRow) {
        if (rows <= 0 || seatsPerRow <= 0) {
            throw new IllegalArgumentException("Hall must have positive rows and seats");
        }
        this.name = name;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
    }

    /**
     * Build a brand-new set of seats for one showing.
     * Layout rule (simple, explainable): the last row is Premium, the row before it
     * is VIP, everything else is Standard.
     */
    public List<Seat> buildSeatLayout() {
        List<Seat> seats = new ArrayList<>();
        for (int row = 1; row <= rows; row++) {
            SeatType type = seatTypeForRow(row);
            for (int number = 1; number <= seatsPerRow; number++) {
                seats.add(SeatFactory.create(type, row, number));
            }
        }
        return seats;
    }

    private SeatType seatTypeForRow(int row) {
        if (row == rows) {
            return SeatType.PREMIUM;
        }
        if (row == rows - 1) {
            return SeatType.VIP;
        }
        return SeatType.STANDARD;
    }

    public int capacity() {
        return rows * seatsPerRow;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getRows() {
        return rows;
    }

    public int getSeatsPerRow() {
        return seatsPerRow;
    }
}
