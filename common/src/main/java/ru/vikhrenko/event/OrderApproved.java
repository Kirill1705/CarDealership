package ru.vikhrenko.event;

import java.util.UUID;

public record OrderApproved(
        UUID orderId,
        String traceId
) {
}
