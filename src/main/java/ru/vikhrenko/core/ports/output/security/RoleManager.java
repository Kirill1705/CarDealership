package ru.vikhrenko.core.ports.output.security;

import ru.vikhrenko.core.role.Role;

import java.util.UUID;

public interface RoleManager {
    boolean hasRole(String role);
    UUID getUserId();
}
