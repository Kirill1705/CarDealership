package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarOrderQuery;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.query.TestDriveQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Role;

import java.util.Collection;
import java.util.List;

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
        return carOrderRepository.find(CarOrderQuery.builder().build());
    }

    @Override
    public Collection<ConfiguredCarOrderDto> showConfiguredCarOrders() {
        checkUser();
        return configuredCarOrderRepository.find(CarOrderQuery.builder().build());
    }

    @Override
    public Collection<TestDriveDto> showTestDriveOrders() {
        return testDriveRepository.find(TestDriveQuery.builder().build());
    }

    @Override
    public void addCarToTestDrive(CarDto car) {
        checkUser();
        carRepository.addToTestDrive(car);
    }

    @Override
    public void deleteCarToTestDrive(ModelDto model) {
        checkUser();
        Collection<CarDto> car = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        carRepository.deleteCarFromTestDrive(car.stream().findAny().get());
    }

    @Override
    public Collection<CarDto> showCarsToTestDrive() {
        checkUser();
        return carRepository.showTestDriveCars();
    }
}
