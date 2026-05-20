package ru.vikhrenko.core.ports.output;

import ru.vikhrenko.event.OrderApproved;
import ru.vikhrenko.event.OrderRejected;
import ru.vikhrenko.event.OrderSentForApprovalDto;

public interface EventPublisher {
    void publishApproved(OrderApproved event);
    void publishRejected(OrderRejected event);
}
