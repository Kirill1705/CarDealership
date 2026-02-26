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
import ru.vikhrenko.core.ports.mapping.UserMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.query.UserQuery;
import ru.vikhrenko.core.ports.output.query.SparePartQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.role.User;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;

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
    public Optional<CarDto> showCar(ModelDto model) {
        checkUser();
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            return Optional.empty();
        }
        return cars.stream().findAny();
    }

    @Override
    public Collection<CarDto> allCars() {
        checkUser();
        return carRepository.find(CarQuery.builder().build());
    }

    @Override
    public Collection<CarDto> filter(CarQuery filters) {
        checkUser();
        return carRepository.find(filters);
    }

    @Override
    public CarOrderDto issueCarOrder(ModelDto model, String clientId) {
        checkUser();
        Optional<CarDto> car = showCar(model);
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car domainCar = CarMapper.fromDto(car.get());
        if (userRepository.find(UserQuery.builder().ids(List.of(clientId)).build()).isEmpty()) {
            throw new EntityNotFoundException(User.class);
        }
        List<User> managers = userRepository.find(UserQuery.builder().roles(List.of(Role.MANAGER.name())).build())
                .stream()
                .map(UserMapper::fromDto)
                .toList();
        User manager = managers.get((int) (Math.random() * managers.size()));
        CarOrder order = new CarOrder(domainCar, new User(Role.CLIENT, clientId), manager);
        CarOrderDto orderDto = OrderMapper.toDto(order);
        long id = carOrderRepository.add(orderDto);
        orderDto.setId(id);
        return orderDto;
    }

    @Override
    public ConfiguredCarOrderDto issueConfiguredCarOrder(ModelDto model, String clientId, Collection<String> components) {
        checkUser();
        Optional<CarDto> car = showCar(model);
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        Car domainCar = CarMapper.fromDto(car.get());
        ConfiguredCar configuredCar = ConfiguredCar.builder()
                .withCar(domainCar)
                .withComponents(validateComponents(components)).build();
        if (userRepository.find(UserQuery.builder().ids(List.of(clientId)).build()).isEmpty()) {
            throw new EntityNotFoundException(UserDto.class);
        }
        List<User> managers = userRepository.find(UserQuery.builder().roles(List.of(Role.MANAGER.name())).build())
                .stream()
                .map(UserMapper::fromDto)
                .toList();
        User manager = managers.get((int) (Math.random() * managers.size()));
        ConfiguredCarOrder order = new ConfiguredCarOrder(configuredCar, new User(Role.CLIENT, clientId), manager);
        ConfiguredCarOrderDto orderDto = OrderMapper.toDto(order);
        long id = configuredCarOrderRepository.add(orderDto);
        orderDto.setId(id);
        return orderDto;
    }

    @Override
    public TestDriveDto issueTestDrive(ModelDto model, String clientId, Date date) {
        checkUser();
        Optional<CarDto> car = showCar(model);
        if (car.isEmpty()) {
            throw new EntityNotFoundException(CarDto.class);
        }
        if (userRepository.find(UserQuery.builder().ids(List.of(clientId)).build()).isEmpty()) {
            throw new EntityNotFoundException(User.class);
        }
        TestDriveOrder order = new TestDriveOrder(new User(Role.CLIENT, clientId), date, CarMapper.fromDto(car.get()));
        TestDriveDto orderDto = OrderMapper.toDto(order);
        long id = testDriveRepository.add(orderDto);
        orderDto.setId(id);
        return orderDto;
    }

    private Collection<SparePart> validateComponents(Collection<String> components) {
        checkUser();
        return sparePartRepository.find(SparePartQuery.builder().names(components).build())
                .stream()
                .map(SparePartMapper::fromDto)
                .toList();
    }
}
