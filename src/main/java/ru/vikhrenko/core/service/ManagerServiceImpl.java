package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Role;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class ManagerServiceImpl extends AbstractUserService implements ManagerService {
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final CarRepository carRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;

    public ManagerServiceImpl(CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, CarRepository carRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, UserRepository userRepository) {
        super(userRepository, Role.MANAGER);
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.carRepository = carRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
    }

    @Override
    public Collection<CarOrderDto> showCarOrders() {
        checkUser();
        return carOrderRepository.findAll();
    }

    @Override
    public Collection<ConfiguredCarOrderDto> showConfiguredCarOrders() {
        checkUser();
        return configuredCarOrderRepository.findAll();
    }

    @Override
    public Collection<TestDriveDto> showTestDriveOrders() {
        return testDriveRepository.findAll();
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
        checkUser();
        return carRepository.find(CarQuery.builder().testDrive(true).build());
    }

    private void setEnableTestDrive(ModelDto model, boolean enabled) {
        checkUser();
        Optional<CarDto> carDto = carRepository.find(CarQuery.builder().models(List.of(model)).build()).stream().findAny();
        if (carDto.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car car = CarMapper.fromDto(carDto.get());
        car.setEnableTestDrive(enabled);
        carRepository.add(CarMapper.toDto(car));
    }
}
