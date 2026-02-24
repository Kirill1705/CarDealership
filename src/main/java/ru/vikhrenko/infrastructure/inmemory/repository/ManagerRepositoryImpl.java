package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.output.query.ManagerQuery;
import ru.vikhrenko.core.ports.output.repository.ManagerRepository;

import java.util.*;

public class ManagerRepositoryImpl implements ManagerRepository {
    private final List<String> entities = new ArrayList<>();
    @Override
    public Collection<String> find(ManagerQuery query) {
        return entities.stream()
                .filter(entity -> QueryProcessor.VALUE.check(entity, query.ids()))
                .toList();
    }

    @Override
    public Optional<String> findRandom() {
        return entities.get((int)(Math.random()*entities.size())).describeConstable();
    }

    @Override
    public void add(String id) {
        entities.add(id);
    }
}
