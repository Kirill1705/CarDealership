package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;

import java.util.Collection;

public interface ManagerService extends UserService {
    Collection<CarOrderDto> showCarOrders();
    Collection<ConfiguredCarOrderDto> showConfiguredCarOrders();
    Collection<TestDriveDto> showTestDriveOrders();
    void addCarToTestDrive(CarDto car);
    void deleteCarToTestDrive(ModelDto model);
    Collection<CarDto> showCarsToTestDrive();
}
