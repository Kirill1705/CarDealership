package ru.vikhrenko.core.ports.mapping.dto;

import java.time.Instant;
import java.util.UUID;

public record TestDriveDto(UUID uuid,
                           UUID user,
                           UUID carId,
                           Instant date) {
}