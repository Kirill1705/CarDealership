package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.*;

import java.util.Collection;

public interface ManagerService extends UserService {
    Collection<CarOrderDto> showCarOrders();
    Collection<ConfiguredCarOrderDto> showConfiguredCarOrders();
    Collection<TestDriveDto> showTestDriveOrders();
    void addCarToTestDrive(ModelDto car);
    void deleteCarToTestDrive(ModelDto model);
    Collection<CarDto> showCarsToTestDrive();
}
