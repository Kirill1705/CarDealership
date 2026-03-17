package ru.vikhrenko.infrastructure.postgres.mapping;

import org.mapstruct.Mapper;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.infrastructure.postgres.jpa.CarJpa;

@Mapper(componentModel = "spring")
public interface CarMapper {
    CarDto toDto(CarJpa carJpa);
    CarJpa toJpa(CarDto carDto);
}
