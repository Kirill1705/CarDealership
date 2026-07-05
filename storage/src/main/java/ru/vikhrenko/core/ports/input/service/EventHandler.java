package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.event.OrderSentForApprovalDto;

public interface EventHandler {
    void handle(OrderSentForApprovalDto event);
}
