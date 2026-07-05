package ru.vikhrenko.dto;

import java.util.List;
import java.util.UUID;

public record SparePartDto(UUID uuid,
                           String type,
                           String name,
                           int costDifference,
                           List<ModelDto> models) {
}
