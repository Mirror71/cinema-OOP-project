package com.cinema.web;

import com.cinema.domain.Movie;
import com.cinema.service.CatalogService;
import com.cinema.web.dto.MovieDto;
import com.cinema.web.dto.ScreeningSummaryDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Web entry point for browsing movies and their screenings.
 *
 * <p>OOP concept: a <b>Controller</b> in the MVC pattern. It does no business logic
 * itself &mdash; it receives HTTP requests, asks the {@link CatalogService} to do the
 * work, and maps the result to {@link MovieDto}s for the JSON response.</p>
 */
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final CatalogService catalog;

    public MovieController(CatalogService catalog) {
        this.catalog = catalog;
    }

    @GetMapping
    public List<MovieDto> list() {
        return catalog.allMovies().stream()
                .map(movie -> MovieDto.from(movie, catalog.screeningsFor(movie.getId()).size()))
                .toList();
    }

    @GetMapping("/{id}")
    public MovieDto get(@PathVariable Long id) {
        Movie movie = catalog.getMovie(id);
        return MovieDto.from(movie, catalog.screeningsFor(id).size());
    }

    @GetMapping("/{id}/screenings")
    public List<ScreeningSummaryDto> screenings(@PathVariable Long id) {
        return catalog.screeningsFor(id).stream()
                .map(ScreeningSummaryDto::from)
                .toList();
    }
}
