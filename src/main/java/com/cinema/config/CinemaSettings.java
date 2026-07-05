package com.cinema.config;

/**
 * <b>Singleton</b> design pattern.
 *
 * <p>There is exactly one cinema configuration in the whole application, so we
 * forbid {@code new CinemaSettings()} (private constructor) and hand out the one
 * shared instance through {@link #getInstance()}.</p>
 *
 * <p>This uses the thread-safe "initialization-on-demand holder" idiom: the inner
 * {@code Holder} class &mdash; and therefore the instance &mdash; is only created the first
 * time {@link #getInstance()} is called, and the JVM guarantees it happens once.</p>
 *
 * <p>OOP concepts: <b>Singleton pattern</b>, <b>static nested class</b>,
 * <b>encapsulation</b> of global configuration.</p>
 */
public final class CinemaSettings {

    private String cinemaName = "Campus Cinema";
    private int maxSeatsPerBooking = 8;

    private CinemaSettings() {
        // private: nobody outside can create another instance
    }

    private static class Holder {
        private static final CinemaSettings INSTANCE = new CinemaSettings();
    }

    public static CinemaSettings getInstance() {
        return Holder.INSTANCE;
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    public int getMaxSeatsPerBooking() {
        return maxSeatsPerBooking;
    }

    public void setMaxSeatsPerBooking(int maxSeatsPerBooking) {
        if (maxSeatsPerBooking <= 0) {
            throw new IllegalArgumentException("maxSeatsPerBooking must be positive");
        }
        this.maxSeatsPerBooking = maxSeatsPerBooking;
    }
}
