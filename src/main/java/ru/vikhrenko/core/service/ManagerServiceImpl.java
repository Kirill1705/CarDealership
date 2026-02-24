package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarOrderQuery;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.query.TestDriveQuery;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;

import java.util.Collection;
import java.util.List;

public class ManagerServiceImpl implements ManagerService {
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final CarRepository carRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;

    public ManagerServiceImpl(CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, CarRepository carRepository, ConfiguredCarOrderRepository configuredCarOrderRepository) {
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.carRepository = carRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
    }

    @Override
    public Collection<CarOrderDto> showCarOrders() {
        return carOrderRepository.find(CarOrderQuery.builder().build());
    }

    @Override
    public Collection<ConfiguredCarOrderDto> showConfiguredCarOrders() {
        return configuredCarOrderRepository.find(CarOrderQuery.builder().build());
    }

    @Override
    public Collection<TestDriveDto> showTestDriveOrders() {
        return testDriveRepository.find(TestDriveQuery.builder().build());
    }

    @Override
    public void addCarToTestDrive(CarDto car) {
        carRepository.addToTestDrive(car);
    }

    @Override
    public void deleteCarToTestDrive(ModelDto model) {
        Collection<CarDto> car = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        carRepository.deleteCarFromTestDrive(car.stream().findAny().get());
    }

    @Override
    public Collection<CarDto> showCarsToTestDrive() {
        return carRepository.showTestDriveCars();
    }
}
