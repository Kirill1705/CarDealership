package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record UserDto(UUID uuid, String role) { }
