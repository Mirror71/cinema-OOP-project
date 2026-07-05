package com.cinema.repository;

import com.cinema.common.Identifiable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * A reusable <b>abstract base class</b> that implements {@link Repository} once,
 * using a thread-safe map as storage. Concrete repositories
 * (e.g. {@code MovieRepository}) simply extend it and instantly get all the
 * CRUD behaviour for free.
 *
 * <p>OOP concepts: <b>Abstract class</b>, <b>Inheritance</b> (code reuse) and
 * <b>Generics</b>. This is the <b>Don't Repeat Yourself (DRY)</b> idea in action &mdash;
 * the storage logic is written exactly once.</p>
 *
 * @param <T> the entity type handled by this repository
 */
public abstract class InMemoryRepository<T extends Identifiable<Long>>
        implements Repository<T, Long> {

    private final Map<Long, T> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            entity.setId(sequence.incrementAndGet()); // auto-generate the id, like a DB
        }
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }

    @Override
    public long count() {
        return store.size();
    }
}
