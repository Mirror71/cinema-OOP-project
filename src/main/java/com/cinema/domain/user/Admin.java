package com.cinema.domain.user;

/**
 * A staff member who can manage movies and screenings.
 *
 * <p>OOP concept: <b>Inheritance</b> + <b>Polymorphism</b>. Notice the booking code
 * never checks {@code if (user instanceof Admin)} &mdash; it just asks
 * {@code user.canManageMovies()} and the right answer comes back automatically.</p>
 */
public class Admin extends User {

    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public String role() {
        return "ADMIN";
    }

    @Override
    public boolean canManageMovies() {
        return true;
    }
}
