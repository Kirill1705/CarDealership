package ru.vikhrenko.core.ports.input.service;

import java.util.UUID;

public interface UserService {
    void authorize(UUID userId);
}
