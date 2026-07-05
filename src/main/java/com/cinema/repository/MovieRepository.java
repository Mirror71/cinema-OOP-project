package com.cinema.repository;

import com.cinema.domain.Movie;
import org.springframework.stereotype.Repository;

/**
 * Stores {@link Movie}s. Gets all CRUD behaviour from {@link InMemoryRepository}
 * by <b>inheritance</b> &mdash; this class only exists to give movies their own type.
 */
@Repository
public class MovieRepository extends InMemoryRepository<Movie> {
}
