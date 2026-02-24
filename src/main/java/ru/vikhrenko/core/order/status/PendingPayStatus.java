package ru.vikhrenko.core.order.status;

import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;
import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.OrderStatus;

public class PendingPayStatus implements OrderStatus {
    private final Order order;

    public PendingPayStatus(Order order) {
        this.order = order;
    }

    @Override
    public void cancel() {
        order.setStatus(new CancelStatus(order));
    }

    @Override
    public void approve() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public void nextStatus() {
        order.setStatus(new PayedStatus(order));
    }

    @Override
    public void pay() {
        order.setStatus(new PayedStatus(order));
    }

    @Override
    public void finish() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public StatusType type() {
        return StatusType.PAY_PENDING;
    }
}
