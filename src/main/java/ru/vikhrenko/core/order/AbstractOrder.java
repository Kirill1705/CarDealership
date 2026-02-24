package ru.vikhrenko.core.order;

import ru.vikhrenko.core.order.status.IssuedStatus;

public abstract class AbstractOrder implements Order {
    private OrderStatus orderStatus = new IssuedStatus(this);
    @Override
    public void setStatus(OrderStatus status) {
        this.orderStatus = status;
    }

    @Override
    public OrderStatus getStatus() {
        return orderStatus;
    }
}
