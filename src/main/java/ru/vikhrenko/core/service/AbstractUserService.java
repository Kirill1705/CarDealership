package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.exception.UnauthorizedException;
import ru.vikhrenko.core.ports.input.service.UserService;
import ru.vikhrenko.core.ports.mapping.UserMapper;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.core.ports.output.repository.UserRepository;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.role.User;

import java.util.Optional;
import java.util.UUID;

public abstract class AbstractUserService implements UserService {
    private final UserRepository repository;
    private final Role role;

    boolean authorized = true;

    public AbstractUserService(UserRepository repository, Role role) {
        this.repository = repository;
        this.role = role;
    }

    @Override
    public void authorize(UUID userId) {
        Optional<UserDto> userDto = repository.find(userId);
        if (userDto.isEmpty()) {
            throw new EntityNotFoundException(UserDto.class);
        }
        User user = UserMapper.fromDto(userDto.get());
        if (user.role() != role) {
            throw new UnauthorizedException(role);
        }
        authorized = true;
    }

    protected void checkUser() {
        if (!authorized) {
            throw new UnauthorizedException(role);
        }
    }
}
