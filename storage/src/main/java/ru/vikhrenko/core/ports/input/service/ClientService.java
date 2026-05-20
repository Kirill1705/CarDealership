package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;

import java.util.Collection;
import java.util.UUID;

public interface ClientService {
    CarDto getById(UUID uuid);

    Collection<CarDto> allCars();

    Collection<CarDto> filter(CarQuery filters);
}
