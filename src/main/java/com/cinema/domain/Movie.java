package com.cinema.domain;

import com.cinema.common.Identifiable;

/**
 * A film that can be shown at the cinema.
 *
 * <p>OOP concepts: <b>Encapsulation</b> (private fields, validation in the
 * constructor), and <b>interface implementation</b> ({@link Identifiable} so it can
 * be stored in the generic repository).</p>
 */
public class Movie implements Identifiable<Long> {

    private Long id;
    private final String title;
    private final String description;
    private final Genre genre;
    private final int durationMinutes;
    private final String posterUrl;

    public Movie(String title, String description, Genre genre,
                 int durationMinutes, String posterUrl) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Movie title is required");
        }
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.title = title;
        this.description = description;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.posterUrl = posterUrl;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Genre getGenre() {
        return genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getPosterUrl() {
        return posterUrl;
    }
}
