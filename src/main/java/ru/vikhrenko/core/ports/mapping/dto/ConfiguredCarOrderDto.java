package ru.vikhrenko.core.ports.mapping.dto;

import java.util.List;
import java.util.UUID;

public record ConfiguredCarOrderDto(UUID uuid,
                                    CarOrderDto order,
                                    List<SparePartDto> components,
                                    int price) {
}