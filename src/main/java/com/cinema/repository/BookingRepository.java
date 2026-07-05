package com.cinema.repository;

import com.cinema.domain.booking.Booking;
import org.springframework.stereotype.Repository;

/** Stores {@link Booking}s. Behaviour inherited from {@link InMemoryRepository}. */
@Repository
public class BookingRepository extends InMemoryRepository<Booking> {
}
