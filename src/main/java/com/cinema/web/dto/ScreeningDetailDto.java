package com.cinema.web.dto;

import com.cinema.domain.Screening;

import java.time.format.DateTimeFormatter;
import java.util.List;

/** Full screening info including the seat-map, used on the booking page. */
public record ScreeningDetailDto(
        Long id,
        String movieTitle,
        String hallName,
        int rows,
        int seatsPerRow,
        String startsAt,
        String pricing,
        List<SeatDto> seats) {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("EEE dd MMM yyyy, HH:mm");

    public static ScreeningDetailDto from(Screening screening) {
        List<SeatDto> seatDtos = screening.getSeats().stream()
                .map(seat -> SeatDto.from(seat, screening))
                .toList();
        return new ScreeningDetailDto(
                screening.getId(),
                screening.getMovie().getTitle(),
                screening.getHall().getName(),
                screening.getHall().getRows(),
                screening.getHall().getSeatsPerRow(),
                screening.getStartsAt().format(FORMAT),
                screening.getPricingStrategy().description(),
                seatDtos);
    }
}
