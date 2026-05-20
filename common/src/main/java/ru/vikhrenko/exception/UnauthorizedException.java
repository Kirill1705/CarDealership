package ru.vikhrenko.exception;

import ru.vikhrenko.role.Role;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(Role required) {
        super("Required role " + required.name());
    }
}
