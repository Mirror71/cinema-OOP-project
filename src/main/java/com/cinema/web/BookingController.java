package com.cinema.web;

import com.cinema.domain.Screening;
import com.cinema.domain.booking.Booking;
import com.cinema.service.BookingService;
import com.cinema.service.CatalogService;
import com.cinema.web.dto.BookingDto;
import com.cinema.web.dto.BookingRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Creates and lists bookings. OOP concept: <b>Controller</b> (MVC). It coordinates
 * two services &mdash; {@link CatalogService} to load the screening, then
 * {@link BookingService} to perform the booking &mdash; and never touches domain rules itself.
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final CatalogService catalog;

    public BookingController(BookingService bookingService, CatalogService catalog) {
        this.bookingService = bookingService;
        this.catalog = catalog;
    }

    @PostMapping
    public BookingDto create(@Valid @RequestBody BookingRequest request) {
        Screening screening = catalog.getScreening(request.screeningId());
        Booking booking = bookingService.book(screening, request.userId(), request.seats());
        return BookingDto.from(booking);
    }

    @GetMapping
    public List<BookingDto> list() {
        return bookingService.allBookings().stream()
                .map(BookingDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    public BookingDto get(@PathVariable Long id) {
        return BookingDto.from(bookingService.getBooking(id));
    }
}
