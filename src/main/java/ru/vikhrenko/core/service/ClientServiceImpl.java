package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.car.configured.ConfiguredCar;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.query.ClientQuery;
import ru.vikhrenko.core.ports.output.query.SparePartQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Client;
import ru.vikhrenko.core.role.Manager;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class ClientServiceImpl implements ClientService {
    private final CarRepository carRepository;
    private final ClientRepository clientRepository;
    private final ManagerRepository managerRepository;
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final SparePartRepository sparePartRepository;

    public ClientServiceImpl(CarRepository carRepository, ClientRepository clientRepository, ManagerRepository managerRepository, CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, SparePartRepository sparePartRepository) {
        this.carRepository = carRepository;
        this.clientRepository = clientRepository;
        this.managerRepository = managerRepository;
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
        this.sparePartRepository = sparePartRepository;
    }

    @Override
    public Optional<CarDto> showCar(ModelDto model) {
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            return Optional.empty();
        }
        return cars.stream().findAny();
    }

    @Override
    public Collection<CarDto> allCars() {
        return carRepository.find(CarQuery.builder().build());
    }

    @Override
    public Collection<CarDto> filter(CarQuery filters) {
        return carRepository.find(filters);
    }

    @Override
    public CarOrderDto issueCarOrder(ModelDto model, String clientId) {
        Optional<CarDto> car = showCar(model);
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car domainCar = CarMapper.fromDto(car.get());
        if (clientRepository.find(ClientQuery.builder().ids(List.of(clientId)).build()).isEmpty()) {
            throw new EntityNotFoundException(Client.class);
        }
        Optional<String> managerId = managerRepository.findRandom();
        if (managerId.isEmpty()) {
            throw new EntityNotFoundException(Manager.class);
        }
        CarOrder order = new CarOrder(domainCar, new Client(clientId), new Manager(managerId.get()));
        CarOrderDto orderDto = OrderMapper.toDto(order);
        long id = carOrderRepository.add(orderDto);
        orderDto.setId(id);
        return orderDto;
    }

    @Override
    public ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, String clientId, Collection<String> components) {
        Optional<CarDto> car = showCar(model);
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car domainCar = CarMapper.fromDto(car.get());
        ConfiguredCar configuredCar = ConfiguredCar.builder()
                .withCar(domainCar)
                .withComponents(validateComponents(components)).build();
        if (clientRepository.find(ClientQuery.builder().ids(List.of(clientId)).build()).isEmpty()) {
            throw new EntityNotFoundException(Client.class);
        }
        Optional<String> managerId = managerRepository.findRandom();
        if (managerId.isEmpty()) {
            throw new EntityNotFoundException(Manager.class);
        }
        ConfiguredCarOrder order = new ConfiguredCarOrder(configuredCar, new Client(clientId), new Manager(managerId.get()));
        ConfiguredCarOrderDto orderDto = OrderMapper.toDto(order);
        long id = configuredCarOrderRepository.add(orderDto);
        orderDto.setId(id);
        return orderDto;
    }

    @Override
    public TestDriveDto issueTestDrive(ModelDto model, String clientId, Date date) {
        Optional<CarDto> car = showCar(model);
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        if (clientRepository.find(ClientQuery.builder().ids(List.of(clientId)).build()).isEmpty()) {
            throw new EntityNotFoundException(Client.class);
        }
        TestDriveOrder order = new TestDriveOrder(new Client(clientId), date, CarMapper.fromDto(car.get()));
        TestDriveDto orderDto = OrderMapper.toDto(order);
        long id = testDriveRepository.add(orderDto);
        orderDto.setId(id);
        return orderDto;
    }

    private Collection<SparePart> validateComponents(Collection<String> components) {
        return sparePartRepository.find(SparePartQuery.builder().names(components).build())
                .stream()
                .map(SparePartMapper::fromDto)
                .toList();
    }
}
