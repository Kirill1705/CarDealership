package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.*;

public class ClientServiceImpl implements ClientService {
    private final CarRepository carRepository;
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final SparePartRepository sparePartRepository;
    private final RoleManager roleManager;

    public ClientServiceImpl(CarRepository carRepository, CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, SparePartRepository sparePartRepository, RoleManager roleManager) {
        this.carRepository = carRepository;
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
        this.sparePartRepository = sparePartRepository;
        this.roleManager = roleManager;
    }

    @Override
    public CarDto showCar(ModelDto model) {
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        return cars.stream().findAny().get();
    }

    @Override
    public Collection<CarDto> allCars() {
        var result = carRepository.find(CarQuery.builder().build());
        return result;
    }

    @Override
    public Collection<CarDto> filter(CarQuery filters) {
        return carRepository.find(filters);
    }

    @Override
    public CarOrderDto issueCarOrder(ModelDto model) {
        CarDto car = showCar(model);
        Car domainCar = CarMapper.fromDto(car);
        CarOrder order = new CarOrder(domainCar, roleManager.getUserId());
        CarOrderDto orderDto = OrderMapper.toDto(order);
        return carOrderRepository.add(orderDto);
    }

    @Override
    public ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, Collection<UUID> components) {
        CarDto car = showCar(model);
        Car domainCar = CarMapper.fromDto(car);
        ConfiguredCarOrder configuredCarOrder = ConfiguredCarOrder.builder()
                .withOrder(domainCar, roleManager.getUserId())
                .withComponents(validateComponents(components))
                .build();
        ConfiguredCarOrderDto result = OrderMapper.toDto(configuredCarOrder);
        return configuredCarOrderRepository.add(result);
    }

    @Override
    public TestDriveDto issueTestDrive(ModelDto model, Date date) {
        CarDto car = showCar(model);
        TestDriveOrder order = new TestDriveOrder(roleManager.getUserId(), date, CarMapper.fromDto(car));
        TestDriveDto orderDto = OrderMapper.toDto(order);
        return testDriveRepository.add(orderDto);
    }

    private Collection<SparePart> validateComponents(Collection<UUID> components) {
        Collection<SparePartDto> dtoComponents = sparePartRepository.find(components);
        if (dtoComponents.size() != components.size()) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
        return dtoComponents.stream()
                .map(SparePartMapper::fromDto)
                .toList();
    }
}
