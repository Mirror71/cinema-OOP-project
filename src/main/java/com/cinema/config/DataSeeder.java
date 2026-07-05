package com.cinema.config;

import com.cinema.domain.Genre;
import com.cinema.domain.Hall;
import com.cinema.domain.Movie;
import com.cinema.domain.Screening;
import com.cinema.domain.pricing.PricingStrategy;
import com.cinema.domain.pricing.StandardPricing;
import com.cinema.domain.pricing.WeekendPricing;
import com.cinema.domain.user.Admin;
import com.cinema.domain.user.Customer;
import com.cinema.repository.HallRepository;
import com.cinema.repository.MovieRepository;
import com.cinema.repository.ScreeningRepository;
import com.cinema.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Fills the in-memory repositories with sample data when the app starts, so the
 * website has something to show. OOP concept: this is just orchestration &mdash; it uses
 * the factories, constructors and repositories the rest of the design provides.
 *
 * <p>It implements {@link CommandLineRunner}, a Spring interface whose
 * {@code run(...)} method is called once after startup.</p>
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final MovieRepository movies;
    private final HallRepository halls;
    private final ScreeningRepository screenings;
    private final UserRepository users;

    public DataSeeder(MovieRepository movies, HallRepository halls,
                      ScreeningRepository screenings, UserRepository users) {
        this.movies = movies;
        this.halls = halls;
        this.screenings = screenings;
        this.users = users;
    }

    @Override
    public void run(String... args) {
        CinemaSettings.getInstance().setCinemaName("Campus Cinema");

        // --- Users (polymorphism: both stored as User) ---
        users.save(new Customer("Eyas", "eyas@example.com"));
        users.save(new Admin("Manager", "admin@example.com"));

        // --- Halls of different sizes ---
        Hall hallA = halls.save(new Hall("Hall A", 6, 10));   // 60 seats
        Hall hallB = halls.save(new Hall("Hall B", 5, 8));    // 40 seats

        // --- Pricing strategies (Strategy pattern) ---
        PricingStrategy standard = new StandardPricing();
        PricingStrategy weekend = new WeekendPricing(20); // +20% surcharge

        // --- Movies ---
        Movie m1 = movies.save(new Movie(
                "Interstellar", "A team travels through a wormhole to save humanity.",
                Genre.SCIFI, 169, poster("Interstellar", "1d3557")));
        Movie m2 = movies.save(new Movie(
                "The Dark Knight", "Batman faces the Joker in Gotham City.",
                Genre.ACTION, 152, poster("The+Dark+Knight", "111111")));
        Movie m3 = movies.save(new Movie(
                "Inside Out", "The emotions inside a young girl's mind.",
                Genre.ANIMATION, 95, poster("Inside+Out", "e63946")));
        Movie m4 = movies.save(new Movie(
                "Parasite", "Two families from very different worlds collide.",
                Genre.THRILLER, 132, poster("Parasite", "2a9d8f")));

        // --- Screenings (composition: movie + hall + time + strategy) ---
        LocalDateTime today = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);

        screenings.save(new Screening(m1, hallA, today.plusDays(1).plusHours(18), standard));
        screenings.save(new Screening(m1, hallB, today.plusDays(2).plusHours(21), weekend));
        screenings.save(new Screening(m2, hallA, today.plusDays(1).with(LocalTime.of(20, 30)), standard));
        screenings.save(new Screening(m2, hallB, today.plusDays(3).plusHours(19), weekend));
        screenings.save(new Screening(m3, hallB, today.plusDays(1).with(LocalTime.of(16, 0)), standard));
        screenings.save(new Screening(m4, hallA, today.plusDays(2).plusHours(22), weekend));

        System.out.printf("[SEED] %d movies, %d screenings, %d halls, %d users loaded for %s%n",
                movies.count(), screenings.count(), halls.count(), users.count(),
                CinemaSettings.getInstance().getCinemaName());
    }

    /** Build a placeholder poster URL so we need no image files. */
    private String poster(String title, String bg) {
        return "https://placehold.co/300x450/" + bg + "/ffffff?text=" + title;
    }
}
