package ru.vikhrenko.event;

import java.util.List;
import java.util.UUID;

public record OrderSentForApprovalDto(
        UUID orderId,
        UUID carId,
        List<UUID> components,
        String traceId
) {
}
