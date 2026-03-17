package ru.vikhrenko.infrastructure.postgres.mapping;

import org.mapstruct.Mapper;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.infrastructure.postgres.jpa.ModelJpa;

@Mapper(componentModel = "spring")
public interface ModelMapper {
    ModelDto toDto(ModelJpa jpa);
    ModelJpa toJpa(ModelDto dto);
}
