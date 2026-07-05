package com.cinema.web.dto;

import com.cinema.domain.Movie;

/**
 * What the frontend needs to know about a movie. OOP concept: <b>record</b> &mdash; an
 * immutable data carrier, and a <b>DTO</b> (Data Transfer Object) that keeps the web
 * layer decoupled from the internal domain model.
 */
public record MovieDto(
        Long id,
        String title,
        String description,
        String genre,
        int durationMinutes,
        String posterUrl,
        int screeningCount) {

    public static MovieDto from(Movie movie, int screeningCount) {
        return new MovieDto(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getGenre().name(),
                movie.getDurationMinutes(),
                movie.getPosterUrl(),
                screeningCount);
    }
}
