package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.ports.output.query.TestDriveQuery;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TestDriveOrderRepositoryImpl implements TestDriveRepository {
    private final List<TestDriveDto> entities = new ArrayList<>();
    @Override
    public Collection<TestDriveDto> find(TestDriveQuery query) {
        return entities.stream()
                .filter(entity ->
                        QueryProcessor.VALUE.check(query.date(), Instant.parse(entity.date())) &&
                        QueryProcessor.VALUE.check(entity.id(), query.ids()) &&
                        QueryProcessor.VALUE.check(entity.clientId().id(), query.clientIds()))
                .toList();
    }

    @Override
    public long add(TestDriveDto order) {
        long id = entities.size();
        order.setId(id);
        entities.add(order);
        return id;
    }

    @Override
    public boolean delete(TestDriveQuery query) {
        return entities.removeAll(find(query));
    }
}
