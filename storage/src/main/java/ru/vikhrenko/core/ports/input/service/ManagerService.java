package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;

import java.util.Collection;

public interface ManagerService {
    void addCarToTestDrive(ModelDto car);

    void deleteCarToTestDrive(ModelDto model);

    Collection<CarDto> showCarsToTestDrive();
}
