package com.cinema.web.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * The JSON the frontend POSTs to create a booking.
 * The {@code @NotNull}/{@code @NotEmpty} annotations let Spring validate the input
 * automatically before our code even runs.
 */
public record BookingRequest(
        @NotNull Long screeningId,
        @NotNull Long userId,
        @NotEmpty List<String> seats) {
}
