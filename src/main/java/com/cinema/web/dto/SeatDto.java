package com.cinema.web.dto;

import com.cinema.domain.Screening;
import com.cinema.domain.seat.Seat;

/** One seat in the seat-map the frontend draws. */
public record SeatDto(
        String label,
        int row,
        int number,
        String type,
        boolean booked,
        double price,
        String priceFormatted) {

    /** Build from a domain seat, asking the screening for its strategy price. */
    public static SeatDto from(Seat seat, Screening screening) {
        return new SeatDto(
                seat.label(),
                seat.getRow(),
                seat.getNumber(),
                seat.type().name(),
                seat.isBooked(),
                screening.priceFor(seat).asDouble(),
                screening.priceFor(seat).format());
    }
}
