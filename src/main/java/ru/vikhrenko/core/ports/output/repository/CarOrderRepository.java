package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.output.query.CarOrderQuery;

import java.util.Collection;

public interface CarOrderRepository {
    Collection<CarOrderDto> find(CarOrderQuery query);
    long add(CarOrderDto order);
    boolean delete(CarOrderQuery query);
}
