package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.query.SparePartQuery;

import java.util.Collection;

public interface SparePartRepository {
    Collection<SparePartDto> find(SparePartQuery query);
    void addSparePart(SparePartDto sparePart);
    boolean deleteSparePart(SparePartQuery query);
}
