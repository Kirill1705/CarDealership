package ru.vikhrenko.infrastructure.postgres.mapping;

import org.mapstruct.Mapper;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.infrastructure.postgres.jpa.UserJpa;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(UserJpa userJpa);
    UserJpa toJpa(UserDto userDto);
}
