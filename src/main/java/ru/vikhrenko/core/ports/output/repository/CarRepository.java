package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.util.Collection;

public interface CarRepository {
    Collection<CarDto> find(CarQuery query);
    void add(CarDto carDto);
    boolean delete(CarQuery query);
    void addToTestDrive(CarDto car);
    boolean deleteCarFromTestDrive(CarDto car);
    Collection<CarDto> showTestDriveCars();
}
