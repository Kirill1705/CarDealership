package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface ConfiguredCarOrderRepository {
    Optional<ConfiguredCarOrderDto> find(UUID id);

    Collection<ConfiguredCarOrderDto> findAll();

    Collection<ConfiguredCarOrderDto> findByClientId(UUID uuid);

    ConfiguredCarOrderDto add(ConfiguredCarOrderDto order);

    void delete(ConfiguredCarOrderDto order);
}
