package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

import java.util.Optional;

public interface ModelRepository {
    Optional<ModelDto> find(ModelDto dto);
    ModelDto add(ModelDto modelDto);
}
