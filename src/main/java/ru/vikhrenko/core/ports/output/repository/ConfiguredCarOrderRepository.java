package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.output.query.CarOrderQuery;

import java.util.Collection;

public interface ConfiguredCarOrderRepository {
    Collection<ConfiguredCarOrderDto> find(CarOrderQuery query);
    long add(ConfiguredCarOrderDto order);
    boolean delete(CarOrderQuery query);
}
