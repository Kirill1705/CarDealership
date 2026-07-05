package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.ports.input.service.ManagerService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.exception.EntityNotFoundException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class ManagerServiceImpl implements ManagerService {
    private final CarRepository carRepository;

    public ManagerServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public void addCarToTestDrive(ModelDto model) {
        setEnableTestDrive(model, true);
    }

    @Override
    public void deleteCarToTestDrive(ModelDto model) {
        setEnableTestDrive(model, false);
    }

    @Override
    public Collection<CarDto> showCarsToTestDrive() {
        return carRepository.find(CarQuery.builder().testDrive(true).build());
    }

    private void setEnableTestDrive(ModelDto model, boolean enabled) {
        Optional<CarDto> carDto = carRepository.find(CarQuery.builder().models(List.of(model)).build()).stream().findAny();
        if (carDto.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car car = CarMapper.fromDto(carDto.get());
        car.setEnableTestDrive(enabled);
        carRepository.add(CarMapper.toDto(car));
    }
}
