package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.dto.CarDto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CarService {
    List<CarDto> getAllCars();
    Optional<CarDto> getCarById(UUID uuid);
}
