package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AdminServiceImpl implements AdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;

    public AdminServiceImpl(CarRepository carRepository, SparePartRepository sparePartRepository, CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository) {
        this.carRepository = carRepository;
        this.sparePartRepository = sparePartRepository;
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
    }

    @Override
    public void deleteCar(ModelDto model) {
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            throw new EntityNotFoundException(ModelDto.class);
        }
        cars.forEach(carRepository::delete);
    }

    @Override
    public void deleteSparePart(UUID uuid) {
        Optional<SparePartDto> spareParts = sparePartRepository.find(uuid);
        if (spareParts.isEmpty()) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
        sparePartRepository.deleteSparePart(spareParts.get());
    }

    @Override
    public void deleteCarOrder(UUID id) {
        Optional<CarOrderDto> carOrderDto = carOrderRepository.find(id);
        if (carOrderDto.isEmpty()) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
        carOrderRepository.delete(carOrderDto.get());
    }

    @Override
    public void deleteTestDriveOrder(UUID id) {
        Optional<TestDriveDto> testDrive = testDriveRepository.find(id);
        if (testDrive.isEmpty()) {
            throw new EntityNotFoundException(TestDriveDto.class);
        }
        testDriveRepository.delete(testDrive.get());
    }

    @Override
    public void deleteConfiguredCarOrder(UUID id) {
        Optional<ConfiguredCarOrderDto> carOrderDto = configuredCarOrderRepository.find(id);
        if (carOrderDto.isEmpty()) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
        configuredCarOrderRepository.delete(carOrderDto.get());
    }
}
