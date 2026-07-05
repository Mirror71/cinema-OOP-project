package com.cinema.web.dto;

import com.cinema.domain.Screening;

import java.time.format.DateTimeFormatter;

/** A short description of a showing, used in lists. */
public record ScreeningSummaryDto(
        Long id,
        String startsAt,
        String hallName,
        String pricing,
        long availableSeats,
        int capacity) {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("EEE dd MMM, HH:mm");

    public static ScreeningSummaryDto from(Screening screening) {
        return new ScreeningSummaryDto(
                screening.getId(),
                screening.getStartsAt().format(FORMAT),
                screening.getHall().getName(),
                screening.getPricingStrategy().description(),
                screening.availableCount(),
                screening.getHall().capacity());
    }
}
