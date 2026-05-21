package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.ports.input.service.CarService;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.dto.CarDto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
public class CarServiceImpl implements CarService {
    private final CarRepository repository;

    @Override
    public List<CarDto> getAllCars() {
        return repository.getAllCars();
    }

    @Override
    public Optional<CarDto> getCarById(UUID uuid) {
        return getAllCars().stream().filter(carDto -> carDto.uuid().equals(uuid)).findAny();
    }
}
