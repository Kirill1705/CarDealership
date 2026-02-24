package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.output.query.ClientQuery;
import ru.vikhrenko.core.ports.output.repository.ClientRepository;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ClientRepositoryImpl implements ClientRepository {
    private final Set<String> entities = new HashSet<>();
    @Override
    public Collection<String> find(ClientQuery query) {
        return entities.stream()
                .filter(entity -> QueryProcessor.VALUE.check(entity, query.ids()))
                .toList();
    }

    @Override
    public void add(String id) {
        entities.add(id);
    }
}
