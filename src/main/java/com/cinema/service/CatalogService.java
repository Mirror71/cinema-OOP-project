package com.cinema.service;

import com.cinema.domain.Hall;
import com.cinema.domain.Movie;
import com.cinema.domain.Screening;
import com.cinema.repository.HallRepository;
import com.cinema.repository.MovieRepository;
import com.cinema.repository.ScreeningRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Read/write operations for the movie catalogue and its screenings.
 *
 * <p>OOP concept: <b>layering / separation of concerns</b>. Controllers talk to
 * this service, the service talks to repositories. Each layer has one job
 * (<b>Single Responsibility Principle</b>). Dependencies are received through the
 * constructor (<b>Dependency Injection</b>), not created with {@code new}, so the
 * service stays easy to test and swap.</p>
 */
@Service
public class CatalogService {

    private final MovieRepository movies;
    private final ScreeningRepository screenings;
    private final HallRepository halls;

    public CatalogService(MovieRepository movies,
                          ScreeningRepository screenings,
                          HallRepository halls) {
        this.movies = movies;
        this.screenings = screenings;
        this.halls = halls;
    }

    // ---- Movies ----

    public List<Movie> allMovies() {
        return movies.findAll();
    }

    public Movie getMovie(Long id) {
        return movies.findById(id)
                .orElseThrow(() -> new BookingException("Movie not found: " + id));
    }

    public Movie addMovie(Movie movie) {
        return movies.save(movie);
    }

    // ---- Halls ----

    public Hall addHall(Hall hall) {
        return halls.save(hall);
    }

    // ---- Screenings ----

    public Screening getScreening(Long id) {
        return screenings.findById(id)
                .orElseThrow(() -> new BookingException("Screening not found: " + id));
    }

    public List<Screening> screeningsFor(Long movieId) {
        return screenings.findByMovieId(movieId);
    }

    public List<Screening> allScreenings() {
        return screenings.findAll();
    }

    public Screening addScreening(Screening screening) {
        return screenings.save(screening);
    }
}
