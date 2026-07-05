package com.cinema.repository;

import com.cinema.domain.Hall;
import org.springframework.stereotype.Repository;

/** Stores {@link Hall}s. Behaviour inherited from {@link InMemoryRepository}. */
@Repository
public class HallRepository extends InMemoryRepository<Hall> {
}
