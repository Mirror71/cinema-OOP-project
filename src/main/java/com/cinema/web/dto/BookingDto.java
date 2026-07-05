package com.cinema.web.dto;

import com.cinema.domain.booking.Booking;

import java.time.format.DateTimeFormatter;
import java.util.List;

/** Confirmation details returned after a successful booking. */
public record BookingDto(
        Long id,
        String movieTitle,
        String startsAt,
        String hallName,
        String customerName,
        List<String> seats,
        double total,
        String totalFormatted,
        String status) {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("EEE dd MMM yyyy, HH:mm");

    public static BookingDto from(Booking booking) {
        List<String> seatLabels = booking.getTickets().stream()
                .map(ticket -> ticket.seatLabel())
                .toList();
        return new BookingDto(
                booking.getId(),
                booking.getScreening().getMovie().getTitle(),
                booking.getScreening().getStartsAt().format(FORMAT),
                booking.getScreening().getHall().getName(),
                booking.getCustomer().getName(),
                seatLabels,
                booking.total().asDouble(),
                booking.total().format(),
                booking.getStatus().name());
    }
}
