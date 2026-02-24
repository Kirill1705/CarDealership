package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.CarRepository;

import java.util.*;

public class CarRepositoryImpl implements CarRepository {
    private final List<CarDto> entities = new ArrayList<>();
    private final List<CarDto> testDriveCars = new ArrayList<>();

    @Override
    public Collection<CarDto> find(CarQuery query) {
        return entities.stream()
                .filter(entity ->
                        QueryProcessor.VALUE.check(query.engineVolume(), entity.engineVolume()) &&
                        QueryProcessor.VALUE.check(query.power(), entity.power()) &&
                        QueryProcessor.VALUE.check(query.price(), entity.price()) &&
                        QueryProcessor.VALUE.check(entity.model(), query.models()) &&
                        QueryProcessor.VALUE.check(entity.engineType(), query.fuelTypes()) &&
                        QueryProcessor.VALUE.check(entity.color(), query.color()) &&
                        QueryProcessor.VALUE.check(entity.bodyType(), query.bodyTypes()) &&
                        QueryProcessor.VALUE.check(entity.driveType(), query.drive()) &&
                        QueryProcessor.VALUE.check(entity.transmissionType(), query.transmissionType()))
                .toList();
    }

    @Override
    public void add(CarDto carDto) {
        entities.add(carDto);
    }

    @Override
    public boolean delete(CarQuery query) {
        return entities.removeAll(find(query));
    }

    @Override
    public void addToTestDrive(CarDto car) {
        testDriveCars.add(car);
    }

    @Override
    public boolean deleteCarFromTestDrive(CarDto car) {
        return testDriveCars.remove(car);
    }

    @Override
    public Collection<CarDto> showTestDriveCars() {
        return Collections.unmodifiableCollection(testDriveCars);
    }
}
