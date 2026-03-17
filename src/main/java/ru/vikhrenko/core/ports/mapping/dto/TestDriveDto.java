package ru.vikhrenko.core.ports.mapping.dto;

import java.time.Instant;
import java.util.UUID;

public record TestDriveDto(UUID uuid,
                           UserDto user,
                           CarDto car,
                           Instant date) {
}