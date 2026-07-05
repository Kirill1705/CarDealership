package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.dto.ModelDto;

import java.util.Optional;

public interface ModelRepository {
    Optional<ModelDto> find(ModelDto dto);

    ModelDto add(ModelDto modelDto);
}
