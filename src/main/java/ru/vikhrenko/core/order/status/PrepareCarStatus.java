package ru.vikhrenko.core.order.status;

import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;
import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.OrderStatus;

public class PrepareCarStatus implements OrderStatus {
    private final Order order;

    public PrepareCarStatus(Order order) {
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
        order.setStatus(new FinishStatus());
    }

    @Override
    public void pay() {
        throw new IncorrectUpdateOrderStatusException();
    }

    @Override
    public void finish() {
        order.setStatus(new FinishStatus());
    }

    @Override
    public StatusType type() {
        return StatusType.CAR_PREPARED;
    }
}
