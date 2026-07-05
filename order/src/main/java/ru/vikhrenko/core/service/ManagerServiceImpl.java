package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;
import ru.vikhrenko.core.exception.InsecureOrderOperation;
import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.Order;
import ru.vikhrenko.core.order.Status;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.ports.output.EventPublisher;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.event.OrderSentForApprovalDto;
import ru.vikhrenko.exception.EntityNotFoundException;
import ru.vikhrenko.role.Role;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
public class ManagerServiceImpl implements ManagerService {
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final RoleManager roleManager;
    private final EventPublisher eventPublisher;

    @Override
    public Collection<CarOrderDto> showCarOrders() {
        if (roleManager.hasRole(Role.MANAGER.name()) || roleManager.hasRole(Role.ADMIN.name())) {
            return carOrderRepository.findAll();
        } else {
            return carOrderRepository.findByClientId(roleManager.getUserId());
        }
    }

    @Override
    public Collection<ConfiguredCarOrderDto> showConfiguredCarOrders() {
        if (roleManager.hasRole(Role.MANAGER.name()) || roleManager.hasRole(Role.ADMIN.name())) {
            return configuredCarOrderRepository.findAll();
        } else {
            return configuredCarOrderRepository.findByClientId(roleManager.getUserId());
        }
    }

    @Override
    public Collection<TestDriveDto> showTestDriveOrders() {
        if (roleManager.hasRole(Role.MANAGER.name()) || roleManager.hasRole(Role.ADMIN.name())) {
            return testDriveRepository.findAll();
        } else {
            return testDriveRepository.findByClientId(roleManager.getUserId());
        }
    }

    @Override
    public CarOrderDto process(UUID uuid, boolean force) {
        Optional<CarOrderDto> dto = carOrderRepository.find(uuid);
        if (dto.isEmpty()) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
        CarOrder order = OrderMapper.fromDto(dto.get());
        if (!force) {
            checkNotPayed(order);
        }
        order.nextStatus();
        sendMessageIfPayed(order, order.getId(), order.getCarId(), List.of());
        CarOrderDto newOrderDto = OrderMapper.toDto(order);
        carOrderRepository.add(newOrderDto);
        return newOrderDto;
    }

    @Override
    public ConfiguredCarOrderDto processConfigured(UUID uuid, boolean force) {
        Optional<ConfiguredCarOrderDto> dtoOptional = configuredCarOrderRepository.find(uuid);
        if (dtoOptional.isEmpty()) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
        ConfiguredCarOrder order = OrderMapper.fromDto(dtoOptional.get());
        if (!force) {
            checkNotPayed(order);
        }
        order.nextStatus();
        sendMessageIfPayed(order, order.getId(), order.getCar(), order.getComponents().stream().toList());
        ConfiguredCarOrderDto newOrderDto = OrderMapper.toDto(order);
        configuredCarOrderRepository.add(newOrderDto);
        return newOrderDto;
    }

    @Override
    public CarOrderDto cancel(UUID uuid) {
        Optional<CarOrderDto> dto = carOrderRepository.find(uuid);
        if (dto.isEmpty()) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
        CarOrder order = OrderMapper.fromDto(dto.get());
        if (roleManager.hasRole(Role.USER.name()) && !order.getClient().equals(roleManager.getUserId())) {
            throw new InsecureOrderOperation(order.getClient(), uuid);
        }
        order.cancel();
        CarOrderDto newOrderDto = OrderMapper.toDto(order);
        carOrderRepository.add(newOrderDto);
        return newOrderDto;
    }

    @Override
    public ConfiguredCarOrderDto cancelConfigured(UUID uuid) {
        Optional<ConfiguredCarOrderDto> dtoOptional = configuredCarOrderRepository.find(uuid);
        if (dtoOptional.isEmpty()) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
        ConfiguredCarOrder order = OrderMapper.fromDto(dtoOptional.get());
        if (roleManager.hasRole(Role.USER.name()) && !order.getClient().equals(roleManager.getUserId())) {
            throw new InsecureOrderOperation(order.getClient(), uuid);
        }
        order.cancel();
        ConfiguredCarOrderDto newOrderDto = OrderMapper.toDto(order);
        configuredCarOrderRepository.add(newOrderDto);
        return newOrderDto;
    }

    private void checkNotPayed(Order order) {
        if (order.getStatus() == Status.PAYED) {
            throw new IncorrectUpdateOrderStatusException("Order isn`t approved yet");
        }
    }

    private void sendMessageIfPayed(Order order, UUID orderId, UUID carId, List<UUID> components) {
        if (order.getStatus() != Status.PAYED) {
            return;
        }
        String traceId = UUID.randomUUID().toString();
        OrderSentForApprovalDto event = new OrderSentForApprovalDto(
                orderId,
                carId,
                components,
                traceId
        );
        eventPublisher.publish(event);
    }
}
