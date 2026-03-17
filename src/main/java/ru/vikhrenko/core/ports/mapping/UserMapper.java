package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.role.User;

public class UserMapper {
    public static UserDto toDto(User user) {
        return new UserDto(
                user.id(),
                user.role().name().toLowerCase()
        );
    }

    public static User fromDto(UserDto userDto) {
        return new User(
                Role.valueOf(userDto.role().toUpperCase()),
                userDto.uuid()
        );
    }
}
