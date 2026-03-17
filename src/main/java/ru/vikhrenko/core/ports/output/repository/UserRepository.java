package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.UserDto;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    Optional<UserDto> find(UUID id);
    Collection<UserDto> findByRole(String role);
    UserDto add(UserDto userDto);
    void delete(UserDto userDto);
}
