package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.Status;
import ru.vikhrenko.core.ports.input.service.EventListenerService;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.event.OrderApproved;
import ru.vikhrenko.event.OrderRejected;

import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

@AllArgsConstructor
public class EventListenerServiceImpl implements EventListenerService {
    private final ManagerService managerService;
    private final CarOrderRepository carOrderRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;

    @Override
    public void approvedEvent(OrderApproved orderApproved) {
        approve(carOrderRepository.find(orderApproved.orderId()), orderApproved.orderId(), OrderMapper::fromDto, uuid -> managerService.process(uuid, true));
        approve(configuredCarOrderRepository.find(orderApproved.orderId()), orderApproved.orderId(), OrderMapper::fromDto, uuid -> managerService.processConfigured(uuid, true));
    }

    @Override
    public void rejectEvent(OrderRejected orderRejected) {
        approve(carOrderRepository.find(orderRejected.orderId()), orderRejected.orderId(), OrderMapper::fromDto, managerService::cancel);
        approve(configuredCarOrderRepository.find(orderRejected.orderId()), orderRejected.orderId(), OrderMapper::fromDto, managerService::cancelConfigured);
    }

    private <T> void approve(Optional<T> dto, UUID uuid, Function<T, Order> mapper, Consumer<UUID> todo) {
        if (dto.isPresent()) {
            Order order = mapper.apply(dto.get());
            if (order.getStatus() == Status.PAYED) {
                todo.accept(uuid);
            }
        }
    }
}
