package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.util.Collection;

public interface CarRepository {
    Collection<CarDto> find(CarQuery query);
    CarDto add(CarDto carDto);
    void delete(CarDto carDto);
}
