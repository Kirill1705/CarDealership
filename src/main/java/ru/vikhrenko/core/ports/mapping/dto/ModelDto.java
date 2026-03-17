package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record ModelDto(UUID uuid, String firmName, String modelName) {
}
