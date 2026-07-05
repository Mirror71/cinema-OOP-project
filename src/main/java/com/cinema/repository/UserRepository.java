package com.cinema.repository;

import com.cinema.domain.user.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/** Stores {@link User}s (both Customers and Admins, thanks to polymorphism). */
@Repository
public class UserRepository extends InMemoryRepository<User> {

    public Optional<User> findByEmail(String email) {
        return findAll().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
