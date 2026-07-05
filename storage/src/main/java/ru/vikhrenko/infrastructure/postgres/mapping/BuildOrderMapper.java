package ru.vikhrenko.infrastructure.postgres.mapping;

import org.mapstruct.Mapper;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;
import ru.vikhrenko.dto.SparePartDto;
import ru.vikhrenko.infrastructure.postgres.jpa.BuildOrderJpa;
import ru.vikhrenko.infrastructure.postgres.jpa.SparePartJpa;

@Mapper(componentModel = "spring")
public interface BuildOrderMapper {
    BuildOrderDto toDto(BuildOrderJpa buildOrderJpa);

    BuildOrderJpa toJpa(BuildOrderDto buildOrderDto);
}
