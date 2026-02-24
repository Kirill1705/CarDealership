package ru.vikhrenko.core.order.status;

import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;
import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.OrderStatus;

public class IssuedStatus implements OrderStatus {
    private final Order order;

    public IssuedStatus(Order order) {
        this.order = order;
    }

    @Override
    public void cancel() {
        order.setStatus(new CancelStatus(order));
    }

    @Override
    public void approve() {
        order.setStatus(new ApprovedStatus(order));
    }

    @Override
    public void nextStatus() {
        order.setStatus(new ApprovedStatus(order));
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
        return StatusType.ISSUED;
    }
}
