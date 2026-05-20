package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Collection;
import java.util.UUID;

public record BuildOrderDto(
        UUID uuid,
        UUID orderId,
        String status,
        UUID carId,
        Collection<UUID> components
) {
}
