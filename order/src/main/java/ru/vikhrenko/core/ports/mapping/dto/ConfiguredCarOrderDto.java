package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Collection;
import java.util.UUID;

public record ConfiguredCarOrderDto(UUID uuid,
                                    UUID carId,
                                    UUID client,
                                    Collection<UUID> components,
                                    int price,
                                    String status) {
}