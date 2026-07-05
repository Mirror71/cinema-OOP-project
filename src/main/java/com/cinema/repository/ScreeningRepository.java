package com.cinema.repository;

import com.cinema.domain.Screening;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Stores {@link Screening}s. Shows that a concrete repository can <b>add its own
 * query methods</b> on top of the inherited CRUD ones.
 */
@Repository
public class ScreeningRepository extends InMemoryRepository<Screening> {

    /** All screenings of one movie. */
    public List<Screening> findByMovieId(Long movieId) {
        return findAll().stream()
                .filter(s -> s.getMovie().getId().equals(movieId))
                .toList();
    }
}
