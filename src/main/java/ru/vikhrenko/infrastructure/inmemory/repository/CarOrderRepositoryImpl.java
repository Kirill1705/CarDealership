package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.output.query.CarOrderQuery;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CarOrderRepositoryImpl implements CarOrderRepository {
    private final List<CarOrderDto> entities = new ArrayList<>();
    @Override
    public Collection<CarOrderDto> find(CarOrderQuery query) {
        return entities.stream()
                .filter(entity ->
                        QueryProcessor.VALUE.check(entity.id(), query.ids()) &&
                        QueryProcessor.VALUE.check(entity.clientId().id(), query.clientIds()) &&
                        QueryProcessor.VALUE.check(entity.status(), query.statuses()) &&
                        QueryProcessor.VALUE.check(entity.managerId().id(), query.managerIds()))
                .toList();
    }

    @Override
    public long add(CarOrderDto order) {
        long id = entities.size();
        order.setId(id);
        entities.add(order);
        return id;
    }

    @Override
    public boolean delete(CarOrderQuery query) {
        return entities.removeAll(find(query));
    }
}
