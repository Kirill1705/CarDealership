package ru.vikhrenko.core.service;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.input.service.ClientService;
import ru.vikhrenko.core.ports.mapping.CarMapper;
import ru.vikhrenko.core.ports.mapping.OrderMapper;
import ru.vikhrenko.core.ports.mapping.SparePartMapper;
import ru.vikhrenko.core.ports.mapping.UserMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.role.User;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.*;

public class ClientServiceImpl extends AbstractUserService implements ClientService {
    private final CarRepository carRepository;
    private final UserRepository userRepository;
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final SparePartRepository sparePartRepository;

    public ClientServiceImpl(CarRepository carRepository, UserRepository userRepository, CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, ConfiguredCarOrderRepository configuredCarOrderRepository, SparePartRepository sparePartRepository) {
        super(userRepository, Role.CLIENT);
        this.carRepository = carRepository;
        this.userRepository = userRepository;
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
        this.sparePartRepository = sparePartRepository;
    }

    @Override
    public CarDto showCar(ModelDto model) {
        checkUser();
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        return cars.stream().findAny().get();
    }

    @Override
    public Collection<CarDto> allCars() {
        checkUser();
        var result = carRepository.find(CarQuery.builder().build());
        return result;
    }

    @Override
    public Collection<CarDto> filter(CarQuery filters) {
        checkUser();
        return carRepository.find(filters);
    }

    @Override
    public CarOrderDto issueCarOrder(ModelDto model, UUID client) {
        checkUser();
        CarDto car = showCar(model);
        Car domainCar = CarMapper.fromDto(car);
        Optional<UserDto> clientDto = userRepository.find(client);
        if (clientDto.isEmpty()) {
            throw new EntityNotFoundException(User.class);
        }
        Collection<UserDto> managersDto = userRepository.findByRole(Role.MANAGER.toString().toLowerCase());
        if (managersDto.isEmpty()) {
            throw new EntityNotFoundException(UserDto.class);
        }
        List<User> managers = managersDto
                .stream()
                .map(UserMapper::fromDto)
                .toList();
        User manager = managers.get((int) (Math.random() * managers.size()));
        CarOrder order = new CarOrder(domainCar, UserMapper.fromDto(clientDto.get()), manager);
        CarOrderDto orderDto = OrderMapper.toDto(order);
        return carOrderRepository.add(orderDto);
    }

    @Override
    public ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, UUID client, Collection<String> components) {
        checkUser();
        CarOrder carOrder = OrderMapper.fromDto(issueCarOrder(model, client));
        ConfiguredCarOrder configuredCarOrder = ConfiguredCarOrder.builder()
                .withOrder(carOrder)
                .withComponents(validateComponents(components))
                .build();
        ConfiguredCarOrderDto result = OrderMapper.toDto(configuredCarOrder);
        return configuredCarOrderRepository.add(result);
    }

    @Override
    public TestDriveDto issueTestDrive(ModelDto model, UUID clientId, Date date) {
        checkUser();
        CarDto car = showCar(model);
        Optional<UserDto> userDto = userRepository.find(clientId);
        if (userDto.isEmpty()) {
            throw new EntityNotFoundException(User.class);
        }
        TestDriveOrder order = new TestDriveOrder(UserMapper.fromDto(userDto.get()), date, CarMapper.fromDto(car));
        TestDriveDto orderDto = OrderMapper.toDto(order);
        return testDriveRepository.add(orderDto);
    }

    private Collection<SparePart> validateComponents(Collection<String> components) {
        checkUser();
        return sparePartRepository.find(components)
                .stream()
                .map(SparePartMapper::fromDto)
                .toList();
    }
}
