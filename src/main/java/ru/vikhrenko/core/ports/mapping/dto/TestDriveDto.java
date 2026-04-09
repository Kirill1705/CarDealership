package ru.vikhrenko.core.ports.mapping.dto;

import java.time.Instant;
import java.util.UUID;

public record TestDriveDto(UUID uuid,
                           UUID user,
                           CarDto car,
                           Instant date) {
}