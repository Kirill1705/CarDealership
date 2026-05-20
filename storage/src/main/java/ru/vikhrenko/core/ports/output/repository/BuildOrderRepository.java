package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface BuildOrderRepository {
    Optional<BuildOrderDto> find(UUID uuid);
    Collection<BuildOrderDto> findAll();
    BuildOrderDto add(BuildOrderDto dto);
    void delete(BuildOrderDto dto);
}
