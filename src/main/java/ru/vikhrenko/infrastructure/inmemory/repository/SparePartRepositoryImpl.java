package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.query.SparePartQuery;
import ru.vikhrenko.core.ports.output.repository.SparePartRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class SparePartRepositoryImpl implements SparePartRepository {
    private final List<SparePartDto> entities = new ArrayList<>();
    @Override
    public Collection<SparePartDto> find(SparePartQuery query) {
        return entities.stream()
                .filter(entity -> QueryProcessor.VALUE.check(entity.name(), query.names()))
                .filter(entity -> {
                    if (query.models() == null)
                        return true;
                    return entity.models().stream()
                            .anyMatch(modelDto -> query.models().contains(modelDto));
                }).toList();
    }

    @Override
    public void addSparePart(SparePartDto sparePart) {
        entities.add(sparePart);
    }

    @Override
    public boolean deleteSparePart(SparePartQuery query) {
        return entities.removeAll(find(query));
    }
}
