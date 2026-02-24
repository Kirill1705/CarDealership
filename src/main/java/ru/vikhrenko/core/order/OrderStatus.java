package ru.vikhrenko.core.order;

import ru.vikhrenko.core.order.status.StatusType;

public interface OrderStatus {
    void cancel();
    void approve();
    void nextStatus();
    void pay();
    void finish();
    StatusType type();
}
