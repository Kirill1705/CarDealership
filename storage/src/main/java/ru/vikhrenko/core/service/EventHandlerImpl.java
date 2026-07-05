package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.ports.input.service.EventHandler;
import ru.vikhrenko.core.ports.input.service.WareHouseAdminService;
import ru.vikhrenko.event.OrderSentForApprovalDto;

@AllArgsConstructor
public class EventHandlerImpl implements EventHandler {
    private final WareHouseAdminService service;

    @Override
    public void handle(OrderSentForApprovalDto event) {
        service.addBuildOrder(event.orderId(), event.carId(), event.components());
    }
}
