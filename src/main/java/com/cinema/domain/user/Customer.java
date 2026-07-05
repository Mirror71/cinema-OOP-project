package com.cinema.domain.user;

/**
 * A normal cinema customer: can browse and book, but cannot manage the catalogue.
 *
 * <p>OOP concept: <b>Inheritance</b> + <b>Polymorphism</b>.</p>
 */
public class Customer extends User {

    public Customer(String name, String email) {
        super(name, email);
    }

    @Override
    public String role() {
        return "CUSTOMER";
    }

    @Override
    public boolean canManageMovies() {
        return false;
    }
}
