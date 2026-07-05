package com.cinema.domain.user;

import com.cinema.common.Identifiable;

/**
 * Base type for every person who can log in.
 *
 * <p>OOP concepts:</p>
 * <ul>
 *   <li><b>Abstract class</b> &mdash; there is no such thing as a generic "user"; a person
 *       is always a {@link Customer} or an {@link Admin}.</li>
 *   <li><b>Encapsulation</b> &mdash; fields are private with validation in the constructor.</li>
 *   <li><b>Polymorphism</b> &mdash; {@link #role()} and {@link #canManageMovies()} are
 *       answered differently by each subclass.</li>
 *   <li><b>Interface implementation</b> &mdash; a user is {@link Identifiable} so it can be
 *       stored in our generic repository.</li>
 * </ul>
 */
public abstract class User implements Identifiable<Long> {

    private Long id;
    private final String name;
    private final String email;

    protected User(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("User name is required");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("A valid email is required");
        }
        this.name = name;
        this.email = email;
    }

    /** The role label, decided by each concrete subclass. */
    public abstract String role();

    /** Authorisation rule expressed with polymorphism instead of an {@code if}. */
    public abstract boolean canManageMovies();

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
