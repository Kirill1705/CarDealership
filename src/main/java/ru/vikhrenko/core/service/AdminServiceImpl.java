package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.query.CarOrderQuery;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.query.SparePartQuery;
import ru.vikhrenko.core.ports.output.query.TestDriveQuery;
import ru.vikhrenko.core.ports.output.repository.*;

import java.util.List;

public class AdminServiceImpl implements AdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ClientRepository clientRepository;
    private final ManagerRepository managerRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;

    public AdminServiceImpl(CarRepository carRepository, SparePartRepository sparePartRepository, CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, ClientRepository clientRepository, ManagerRepository managerRepository, ConfiguredCarOrderRepository configuredCarOrderRepository) {
        this.carRepository = carRepository;
        this.sparePartRepository = sparePartRepository;
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.clientRepository = clientRepository;
        this.managerRepository = managerRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
    }

    @Override
    public void deleteCar(ModelDto model) {
        if (!carRepository.delete(CarQuery.builder().models(List.of(model)).build())) {
            throw new EntityNotFoundException(ModelDto.class);
        }
    }

    @Override
    public void deleteSparePart(String name) {
        if (!sparePartRepository.deleteSparePart(SparePartQuery.builder().names(List.of(name)).build())) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
    }

    @Override
    public void deleteCarOrder(long id) {
        if (!carOrderRepository.delete(CarOrderQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
    }

    @Override
    public void deleteTestDriveOrder(long id) {
        if (!testDriveRepository.delete(TestDriveQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(TestDriveQuery.class);
        }
    }

    @Override
    public void deleteConfiguredCarOrder(long id) {
        if (!configuredCarOrderRepository.delete(CarOrderQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
    }

    @Override
    public void addClient(String id) {
        clientRepository.add(id);
    }

    @Override
    public void addManager(String id) {
        managerRepository.add(id);
    }
}
