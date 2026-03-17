package ru.vikhrenko.infrastructure.postgres.mapping;

import org.mapstruct.Mapper;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.infrastructure.postgres.jpa.SparePartJpa;

@Mapper(componentModel = "spring")
public interface SparePartMapper {
    SparePartDto toDto(SparePartJpa sparePartJpa);
    SparePartJpa toJpa(SparePartDto sparePartDto);
}
