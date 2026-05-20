package ru.vikhrenko.dto;

import java.util.UUID;

public record ModelDto(UUID uuid, String firmName, String modelName) {
}
