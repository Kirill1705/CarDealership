package ru.vikhrenko.event;

import java.util.UUID;

public record OrderRejected(
        UUID orderId,
        String traceId,
        String reason
) {
}
