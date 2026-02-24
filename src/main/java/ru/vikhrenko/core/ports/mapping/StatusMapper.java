package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.OrderStatus;
import ru.vikhrenko.core.order.status.*;

public final class StatusMapper {
    public static OrderStatus fromDto(String status, Order order) {
        StatusType type = StatusType.valueOf(status.toUpperCase());
        switch (type) {
            case ISSUED -> {
                return new IssuedStatus(order);
            }
            case APPROVED -> {
                return new ApprovedStatus(order);
            }
            case PAY_PENDING -> {
                return new PendingPayStatus(order);
            }
            case PAYED -> {
                return new PayedStatus(order);
            }
            case CAR_PREPARED -> {
                return new PrepareCarStatus(order);
            }
            case FINISHED -> {
                return new FinishStatus();
            }
            case CANCELED -> {
                return new CancelStatus(order);
            }
        }
        throw new RuntimeException("Unknown status " + status);
    }

    public static String toDto(OrderStatus orderStatus) {
        return orderStatus.type().name();
    }
}
