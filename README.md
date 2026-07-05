# Campus Cinema

A movie theater booking system built with Spring Boot, created as an OOP exam
project. It demonstrates the four pillars of object-oriented programming
(encapsulation, inheritance, polymorphism, abstraction), SOLID principles, and
several classic design patterns through a working, runnable application.

## Features

- Browse a catalog of movies and their screenings
- View seat availability for a screening (Standard / VIP / Premium seats)
- Book one or more seats for a screening
- Weekend pricing surcharge vs. standard pricing
- Console notification when a booking is confirmed
- Simple static frontend (HTML/JS) backed by a REST API

## Tech Stack

- Java 21
- Spring Boot 4.1 (Web MVC, Validation)
- Maven (via included wrapper — no local Maven install needed)
- In-memory storage (no database required)

## Requirements

- Java 21 or later installed (`java -version` to check)
- No need to install Maven separately — this project includes the Maven
  Wrapper (`mvnw` / `mvnw.cmd`)

## Running the Application

Clone or unzip the project, then from the `cinema` folder:

**macOS / Linux**
```bash
./mvnw spring-boot:run
```

**Windows**
```bash
mvnw.cmd spring-boot:run
```

Once you see `Started CinemaApplication` in the console, open:

```
http://localhost:8080
```

Sample data (movies, halls, screenings, and two users) is seeded
automatically on startup — no setup steps required.

To stop the server, press `Ctrl+C` in the terminal.

## Sample Data

Seeded automatically each time the app starts:

| Users            | Role     |
|-------------------|----------|
| Eyas (eyas@example.com) | Customer |
| Manager (admin@example.com) | Admin |

4 movies (*Interstellar*, *The Dark Knight*, *Inside Out*, *Parasite*) across
2 halls, with 6 screenings using either standard or weekend (+20%) pricing.

## REST API

| Method | Endpoint                          | Description                        |
|--------|------------------------------------|-------------------------------------|
| GET    | `/api/movies`                     | List all movies                    |
| GET    | `/api/movies/{id}`                | Get one movie                      |
| GET    | `/api/movies/{id}/screenings`     | Screenings for a movie             |
| GET    | `/api/screenings/{id}`            | Screening detail incl. seat map    |
| POST   | `/api/bookings`                   | Create a booking                   |
| GET    | `/api/bookings`                   | List all bookings                  |
| GET    | `/api/bookings/{id}`              | Get one booking                    |
| GET    | `/api/app`                        | App/user info                      |

**Example booking request** (`POST /api/bookings`):
```json
{
  "screeningId": 1,
  "userId": 1,
  "seats": ["R1-1", "R1-2"]
}
```

## Project Structure

```
src/main/java/com/cinema/
├── CinemaApplication.java       # Spring Boot entry point
├── common/                      # Shared types: Money, Identifiable
├── config/                      # CinemaSettings (Singleton), DataSeeder
├── domain/                      # Core model: Movie, Hall, Screening
│   ├── seat/                    # Seat hierarchy + Factory pattern
│   ├── pricing/                 # Strategy pattern (pricing rules)
│   ├── user/                    # User hierarchy (Customer / Admin)
│   └── booking/                 # Booking, Ticket, BookingStatus
├── notification/                # Observer pattern (booking notifications)
├── repository/                  # Generic in-memory repository layer
├── service/                     # BookingService, CatalogService
└── web/                         # REST controllers + DTOs
```

## Design Patterns Used

| Pattern     | Where                                              |
|-------------|-----------------------------------------------------|
| Factory     | `SeatFactory` creates the right `Seat` subclass     |
| Strategy    | `PricingStrategy` (`StandardPricing`, `WeekendPricing`) |
| Singleton   | `CinemaSettings` (thread-safe holder idiom)         |
| Observer    | `BookingNotifier` + `BookingObserver`               |
| Repository  | `InMemoryRepository<T>` generic base class          |

See `EXAM_GUIDE.md` for a full walkthrough mapping each OOP concept and
pattern to specific files, plus a step-by-step trace of the booking flow.

## Notes & Limitations

- **Storage is in-memory only** — all data resets when the app restarts.
  There is no database.
- **No authentication enforcement** — `Admin` and `Customer` roles exist in
  the model, but endpoints don't currently check them.
- **Minimal test coverage** — only a Spring context-load test is included.

These are intentional scope limits for an exam-focused demo, not bugs.
