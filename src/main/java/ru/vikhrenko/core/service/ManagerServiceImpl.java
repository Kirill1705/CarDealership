package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.exception.InsecureOrderOperation;
import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.core.role.Role;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ManagerServiceImpl implements ManagerService {
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final CarRepository carRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final RoleManager roleManager;

    public ManagerServiceImpl(CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, CarRepository carRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, RoleManager roleManager) {
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.carRepository = carRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
        this.roleManager = roleManager;
    }

    @Override
    public Collection<CarOrderDto> showCarOrders() {
        if (roleManager.hasRole(Role.MANAGER.name()) || roleManager.hasRole(Role.ADMIN.name())) {
            return carOrderRepository.findAll();
        }
        else {
            return carOrderRepository.findByClientId(roleManager.getUserId());
        }
    }

    @Override
    public Collection<ConfiguredCarOrderDto> showConfiguredCarOrders() {
        if (roleManager.hasRole(Role.MANAGER.name()) || roleManager.hasRole(Role.ADMIN.name())) {
            return configuredCarOrderRepository.findAll();
        }
        else {
            return configuredCarOrderRepository.findByClientId(roleManager.getUserId());
        }
    }

    @Override
    public Collection<TestDriveDto> showTestDriveOrders() {
        if (roleManager.hasRole(Role.MANAGER.name()) || roleManager.hasRole(Role.ADMIN.name())) {
            return testDriveRepository.findAll();
        }
        else {
            return testDriveRepository.findByClientId(roleManager.getUserId());
        }
    }

    @Override
    public void addCarToTestDrive(ModelDto model) {
        setEnableTestDrive(model, true);
    }

    @Override
    public void deleteCarToTestDrive(ModelDto model) {
        setEnableTestDrive(model, false);
    }

    @Override
    public Collection<CarDto> showCarsToTestDrive() {
        return carRepository.find(CarQuery.builder().testDrive(true).build());
    }

    @Override
    public CarOrderDto process(UUID uuid) {
        Optional<CarOrderDto> dto = carOrderRepository.find(uuid);
        if (dto.isEmpty()) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
        CarOrder order = OrderMapper.fromDto(dto.get());
        order.nextStatus();
        CarOrderDto newOrderDto = OrderMapper.toDto(order);
        carOrderRepository.add(newOrderDto);
        return newOrderDto;
    }

    @Override
    public ConfiguredCarOrderDto processConfigured(UUID uuid) {
        Optional<ConfiguredCarOrderDto> dtoOptional = configuredCarOrderRepository.find(uuid);
        if (dtoOptional.isEmpty()) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
        ConfiguredCarOrder order = OrderMapper.fromDto(dtoOptional.get());
        order.nextStatus();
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

    private void setEnableTestDrive(ModelDto model, boolean enabled) {
        Optional<CarDto> carDto = carRepository.find(CarQuery.builder().models(List.of(model)).build()).stream().findAny();
        if (carDto.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car car = CarMapper.fromDto(carDto.get());
        car.setEnableTestDrive(enabled);
        carRepository.add(CarMapper.toDto(car));
    }
}
