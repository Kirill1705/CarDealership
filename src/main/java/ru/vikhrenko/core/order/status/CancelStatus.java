package ru.vikhrenko.core.order.status;

import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;
import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.OrderStatus;

public class CancelStatus implements OrderStatus {
    private final Order order;

    public CancelStatus(Order order) {
        this.order = order;
    }

    @Override
    public void cancel() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public void approve() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public void nextStatus() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public void pay() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public void finish() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public StatusType type() {
        return StatusType.CANCELED;
    }
}
