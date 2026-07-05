package com.cinema.web;

import com.cinema.config.CinemaSettings;
import com.cinema.domain.user.User;
import com.cinema.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Small endpoint giving the frontend the cinema name (from the {@link CinemaSettings}
 * <b>Singleton</b>) and the "logged in" demo customer. In a real app this would come
 * from authentication; for the project we just pick the first customer.
 */
@RestController
@RequestMapping("/api/app")
public class AppController {

    private final UserRepository users;

    public AppController(UserRepository users) {
        this.users = users;
    }

    @GetMapping
    public Map<String, Object> info() {
        User demo = users.findAll().stream()
                .filter(u -> !u.canManageMovies()) // a customer, not an admin
                .findFirst()
                .orElseThrow();
        return Map.of(
                "cinemaName", CinemaSettings.getInstance().getCinemaName(),
                "maxSeatsPerBooking", CinemaSettings.getInstance().getMaxSeatsPerBooking(),
                "userId", demo.getId(),
                "userName", demo.getName());
    }
}
