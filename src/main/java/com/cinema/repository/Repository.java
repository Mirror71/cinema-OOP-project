package com.cinema.repository;

import com.cinema.common.Identifiable;

import java.util.List;
import java.util.Optional;

/**
 * Generic <b>Repository</b> design pattern.
 *
 * <p>It hides "how objects are stored" behind a small contract. Today the
 * implementation is an in-memory map; if you later switched to a real SQL
 * database, the services using this interface would not change at all
 * (this is the <b>Dependency Inversion Principle</b> &mdash; the "D" in SOLID).</p>
 *
 * <p>OOP concepts: <b>Interface</b>, <b>Generics</b> ({@code <T, ID>}), and the
 * Repository pattern.</p>
 *
 * @param <T>  the entity type, which must be {@link Identifiable}
 * @param <ID> the identifier type
 */
public interface Repository<T extends Identifiable<ID>, ID> {

    /** Insert (if new) or update (if it already has an id) and return the saved entity. */
    T save(T entity);

    Optional<T> findById(ID id);

    List<T> findAll();

    void deleteById(ID id);

    long count();
}
