package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface SparePartRepository {
    Optional<SparePartDto> find(UUID id);
    Collection<SparePartDto> find(Collection<String> names);
    Collection<SparePartDto> findAll();
    SparePartDto addSparePart(SparePartDto sparePart);
    void deleteSparePart(SparePartDto sparePartDto);
}
