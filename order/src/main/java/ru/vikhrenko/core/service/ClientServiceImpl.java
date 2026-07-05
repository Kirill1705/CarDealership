package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;
import ru.vikhrenko.core.ports.output.rest.StorageService;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.dto.CarDto;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

@AllArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final StorageService storageService;
    private final RoleManager roleManager;

    @Override
    public CarOrderDto issueCarOrder(UUID carId) {
        CarDto car = storageService.getCar(carId);
        CarOrder order = new CarOrder(car.uuid(), roleManager.getUserId(), car.price());
        CarOrderDto orderDto = OrderMapper.toDto(order);
        return carOrderRepository.add(orderDto);
    }

    @Override
    public ConfiguredCarOrderDto issueConfiguredCarOrder(UUID carId, Collection<UUID> components) {
        CarDto car = storageService.getCar(carId);
        ConfiguredCarOrder configuredCarOrder = ConfiguredCarOrder.builder()
                .withOrder(car, roleManager.getUserId())
                .withComponents(components.stream().map(storageService::getSparePart).toList())
                .build();
        ConfiguredCarOrderDto result = OrderMapper.toDto(configuredCarOrder);
        return configuredCarOrderRepository.add(result);
    }

    @Override
    public TestDriveDto issueTestDrive(UUID carId, Date date) {
        CarDto car = storageService.getCar(carId);
        TestDriveOrder order = new TestDriveOrder(roleManager.getUserId(), date, car.uuid());
        TestDriveDto orderDto = OrderMapper.toDto(order);
        return testDriveRepository.add(orderDto);
    }
}
