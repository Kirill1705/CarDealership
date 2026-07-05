package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.dto.CarDto;

import java.util.List;

public interface CarRepository {
    List<CarDto> getAllCars();
}
