package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.core.ports.output.query.UserQuery;

import java.util.Collection;

public interface UserRepository {
    Collection<UserDto> find(UserQuery query);
    void add(UserDto userDto);
    boolean delete(UserQuery query);
}
