package ru.vikhrenko.core.ports.output;

import ru.vikhrenko.event.OrderSentForApprovalDto;

public interface EventPublisher {
    void publish(OrderSentForApprovalDto event);
}
