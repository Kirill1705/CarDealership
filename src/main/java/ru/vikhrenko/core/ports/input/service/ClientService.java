package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.util.Collection;
import java.util.Date;
import java.util.Optional;

public interface ClientService extends UserService {
    Optional<CarDto> showCar(ModelDto model);
    Collection<CarDto> allCars();
    Collection<CarDto> filter(CarQuery filters);
    CarOrderDto issueCarOrder(ModelDto model, String clientId);
    ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, String clientId, Collection<String> components);
    TestDriveDto issueTestDrive(ModelDto model, String clientId, Date date);
}
