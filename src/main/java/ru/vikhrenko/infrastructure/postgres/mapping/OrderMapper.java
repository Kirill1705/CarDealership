package ru.vikhrenko.infrastructure.postgres.mapping;

import org.mapstruct.Mapper;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.infrastructure.postgres.jpa.CarOrderJpa;
import ru.vikhrenko.infrastructure.postgres.jpa.ConfiguredCarOrderJpa;
import ru.vikhrenko.infrastructure.postgres.jpa.TestDriveOrderJpa;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    CarOrderDto toDto(CarOrderJpa carOrderJpa);
    CarOrderJpa toJpa(CarOrderDto carOrderDto);
    ConfiguredCarOrderDto toDto(ConfiguredCarOrderJpa carOrderJpa);
    ConfiguredCarOrderJpa toJpa(ConfiguredCarOrderDto carOrderDto);
    TestDriveDto toDto(TestDriveOrderJpa testDriveOrderJpa);
    TestDriveOrderJpa toJpa(TestDriveDto testDriveDto);
}
