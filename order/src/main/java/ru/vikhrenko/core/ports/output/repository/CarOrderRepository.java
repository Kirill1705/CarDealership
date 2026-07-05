package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface CarOrderRepository {
    Optional<CarOrderDto> find(UUID id);

    Collection<CarOrderDto> findAll();

    Collection<CarOrderDto> findByClientId(UUID uuid);

    CarOrderDto add(CarOrderDto order);

    void delete(CarOrderDto order);
}
