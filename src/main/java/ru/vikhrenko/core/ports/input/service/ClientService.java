package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

public interface ClientService {
    CarDto showCar(ModelDto model);
    Collection<CarDto> allCars();
    Collection<CarDto> filter(CarQuery filters);
    CarOrderDto issueCarOrder(ModelDto model);
    ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, Collection<UUID> components);
    TestDriveDto issueTestDrive(ModelDto model, Date date);
}
