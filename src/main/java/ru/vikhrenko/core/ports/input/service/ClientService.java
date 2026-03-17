package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

public interface ClientService extends UserService {
    CarDto showCar(ModelDto model);
    Collection<CarDto> allCars();
    Collection<CarDto> filter(CarQuery filters);
    CarOrderDto issueCarOrder(ModelDto model, UUID client);
    ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, UUID client, Collection<String> components);
    TestDriveDto issueTestDrive(ModelDto model, UUID clientId, Date date);
}
