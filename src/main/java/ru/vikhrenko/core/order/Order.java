package ru.vikhrenko.core.order;

public interface Order {
    void setStatus(OrderStatus status);
    OrderStatus getStatus();
}
