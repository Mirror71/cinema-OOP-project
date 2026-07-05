# Campus Cinema — OOP Exam Guide

A cinema booking website. The **backend is Java (Spring Boot)** and holds all the
object-oriented design; the **frontend is plain HTML + Tailwind CSS + a little
JavaScript** that just draws what the backend returns.

> The Java side is where the marks are. This guide tells you exactly where each
> OOP concept and design pattern lives so you can point to it and explain it.

---

## 1. How to run it

```powershell
cd cinema
.\mvnw.cmd spring-boot:run
```

Then open **http://localhost:8080** in a browser. Sample movies, halls and
screenings are created automatically at startup. To stop it press `Ctrl + C`.

(No database or extra install is needed — data lives in memory and resets each run.)

---

## 2. The big picture (layered architecture)

```
Browser (HTML + Tailwind + app.js)
        │  HTTP / JSON
        ▼
Controllers   (web/)         ← receive requests, return JSON. NO business logic.
        ▼
Services      (service/)     ← the use cases / rules (booking, catalogue)
        ▼
Domain model  (domain/)      ← the OOP heart: Movie, Seat, Screening, Booking…
        ▼
Repositories  (repository/)  ← store and fetch objects
```

Each layer only talks to the one below it. This is **separation of concerns**:
every class has one job. It also makes the design easy to explain one layer at a time.

---

## 3. The four pillars of OOP — where to point

| Pillar | Where it lives | What to say |
|---|---|---|
| **Encapsulation** | `Money`, `Seat`, `Movie`, `Booking` … | Fields are `private`; they can only change through methods that validate the rules. e.g. a `Seat` can only be booked via `book()`, which refuses if already booked. |
| **Inheritance** | `Seat` → `StandardSeat`/`VipSeat`/`PremiumSeat`; `User` → `Customer`/`Admin`; every concrete repo extends `InMemoryRepository` | Subclasses reuse the parent's code instead of copying it. |
| **Polymorphism** | `seat.basePrice()`, `user.canManageMovies()`, `strategy.priceFor(seat)` | Calling one method runs different code depending on the real object type — **no `if`/`switch` on type**. |
| **Abstraction** | `abstract class Seat`, `abstract class User`, interfaces `PricingStrategy`, `Repository`, `BookingObserver` | We program to the idea ("a seat", "a price strategy"), not to a specific class. |

### The star example: Seat
`domain/seat/Seat.java` is `abstract` with an abstract `basePrice()`.
- `StandardSeat` returns $9, `VipSeat` $15, `PremiumSeat` $22.
- Anywhere in the code we just call `seat.basePrice()` and the **right price comes
  back automatically** — that single line demonstrates inheritance, polymorphism
  and abstraction together.

---

## 4. Design patterns — where to point

| Pattern | File(s) | One-line explanation |
|---|---|---|
| **Strategy** | `domain/pricing/PricingStrategy` + `StandardPricing`, `WeekendPricing` | Pricing is a swappable behaviour; a `Screening` holds whichever strategy applies. Weekend showings add +20% with zero change to the booking code. |
| **Factory** | `domain/seat/SeatFactory` | One place decides which concrete `Seat` class to build. To add a seat type you change only this file. |
| **Singleton** | `config/CinemaSettings` | Exactly one settings object (private constructor + `getInstance()`), holding the cinema name and max-seats rule. |
| **Observer** | `notification/BookingObserver`, `BookingNotifier`, `ConsoleEmailObserver` | When a booking is confirmed, every registered observer is notified (the email observer prints a confirmation). The booking code doesn't know who is listening. |
| **Repository** | `repository/Repository<T,ID>` + `InMemoryRepository` + concrete repos | Hides *how* objects are stored. Could be swapped for a SQL database without touching the services. |
| **MVC** | `web/` controllers + `web/dto` + `static/` views | Model–View–Controller: the structure of the whole web layer. |
| **DTO** | `web/dto/*` (Java `record`s) | Data Transfer Objects keep the web/JSON shape separate from the internal domain. |

---

## 5. SOLID principles — quick answers

- **S — Single Responsibility:** controllers route, services hold rules, repositories
  store, domain objects model reality. Each class has one reason to change.
- **O — Open/Closed:** add a new `PricingStrategy`, `Seat` type, or `BookingObserver`
  **without modifying existing code** — you just add a new class.
- **L — Liskov Substitution:** anywhere a `Seat` is expected, any subclass works;
  anywhere a `User` is expected, a `Customer` or `Admin` works.
- **I — Interface Segregation:** small focused interfaces (`PricingStrategy`,
  `BookingObserver`, `Identifiable`) instead of one giant interface.
- **D — Dependency Inversion:** services depend on the `Repository` *interface*, not
  on the in-memory implementation. Spring injects the concrete one through the constructor.

---

## 6. Walk through one booking (great for the oral exam)

1. The browser POSTs `{ screeningId, userId, seats:["R5-1",...] }` to `BookingController`.
2. The controller loads the `Screening` from `CatalogService` and calls
   `BookingService.book(...)`.
3. `BookingService`:
   - reads the max-seats rule from the **Singleton** `CinemaSettings`;
   - resolves each label to a real, still-free `Seat`;
   - calls `seat.book()` (**encapsulation**) and prices it with the screening's
     **Strategy** (`screening.priceFor(seat)`);
   - builds a `Booking` (which owns its `Ticket`s — **composition**);
   - saves it through the **Repository** and fires the **Observer** notification.
4. The booking is mapped to a `BookingDto` and returned as JSON; the page shows the
   confirmation screen.

That single method touches Singleton, Strategy, Observer, Repository, encapsulation
and composition — a perfect thing to explain if asked "show me your OOP".

---

## 7. Likely exam questions & answers

- **"Where is polymorphism?"** → `Seat.basePrice()` / pricing strategies / `User.canManageMovies()`.
- **"Why is `Seat` abstract?"** → A generic "seat" has no price; only concrete kinds do.
  Making it abstract forbids meaningless `new Seat()` and forces each kind to define a price.
- **"How would you add a 'student discount'?"** → Add one class implementing
  `PricingStrategy`; nothing else changes (Open/Closed).
- **"How would you add SMS confirmations?"** → Add one class implementing
  `BookingObserver`; it auto-registers (Open/Closed + Observer).
- **"How would you switch to a real database?"** → Replace `InMemoryRepository` with a
  JPA-backed one; services are unchanged (Dependency Inversion + Repository).
- **"Why DTOs?"** → To not expose internal domain objects directly and to control the
  JSON shape (decoupling the web layer from the model).

---

## 8. Package map (cheat sheet)

```
com.cinema
├── common/        Identifiable (interface, generics), Money (value object)
├── domain/        Movie, Genre, Hall, Screening
│   ├── seat/      Seat (abstract) + Standard/Vip/Premium, SeatType, SeatFactory
│   ├── user/      User (abstract) + Customer, Admin
│   ├── booking/   Booking, Ticket, BookingStatus
│   └── pricing/   PricingStrategy (interface) + Standard/Weekend  (Strategy)
├── repository/    Repository<T,ID>, InMemoryRepository, + concrete repos
├── service/       CatalogService, BookingService, BookingException
├── notification/  BookingObserver, BookingNotifier, ConsoleEmailObserver  (Observer)
├── config/        CinemaSettings (Singleton), DataSeeder
└── web/           Controllers + dto/ (records / DTOs)            (MVC)
```
