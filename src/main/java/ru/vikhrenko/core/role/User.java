package ru.vikhrenko.core.role;

import java.util.UUID;

public record User(Role role, UUID id) {}
