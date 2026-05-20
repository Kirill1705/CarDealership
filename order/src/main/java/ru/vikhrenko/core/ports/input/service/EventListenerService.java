package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.event.OrderApproved;
import ru.vikhrenko.event.OrderRejected;

public interface EventListenerService {
    void approvedEvent(OrderApproved orderApproved);

    void rejectEvent(OrderRejected orderRejected);
}
