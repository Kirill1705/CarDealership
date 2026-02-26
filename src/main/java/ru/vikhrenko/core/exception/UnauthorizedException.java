package ru.vikhrenko.core.exception;

import ru.vikhrenko.core.role.Role;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(Role required) {
        super("Required role " + required.name());
    }
}
