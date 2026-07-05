package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record OutboxMessageDto(
        UUID id,
        String payLoad,
        String traceId,
        boolean sent
) {
}
