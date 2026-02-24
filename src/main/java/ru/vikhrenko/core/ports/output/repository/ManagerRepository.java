package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.output.query.ManagerQuery;

import java.util.Collection;
import java.util.Optional;

public interface ManagerRepository {
    Collection<String> find(ManagerQuery query);
    Optional<String> findRandom();
    void add(String id);
}
