package ru.vikhrenko.core.service;

import lombok.AllArgsConstructor;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;
import ru.vikhrenko.exception.EntityNotFoundException;

import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
public class AdminServiceImpl implements AdminService {
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;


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
