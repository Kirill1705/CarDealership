package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.UserMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.role.User;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AdminServiceImpl extends AbstractUserService implements AdminService {
    private final CarRepository carRepository;
    private final SparePartRepository sparePartRepository;
    private final CarOrderRepository carOrderRepository;
    private final TestDriveRepository testDriveRepository;
    private final ConfiguredCarOrderRepository configuredCarOrderRepository;
    private final UserRepository userRepository;

    public AdminServiceImpl(CarRepository carRepository, SparePartRepository sparePartRepository, CarOrderRepository carOrderRepository, TestDriveRepository testDriveRepository, UserRepository userRepository, ConfiguredCarOrderRepository configuredCarOrderRepository) {
        super(userRepository, Role.ADMIN);
        this.carRepository = carRepository;
        this.sparePartRepository = sparePartRepository;
        this.carOrderRepository = carOrderRepository;
        this.testDriveRepository = testDriveRepository;
        this.configuredCarOrderRepository = configuredCarOrderRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void deleteCar(ModelDto model) {
        checkUser();
        Collection<CarDto> cars = carRepository.find(CarQuery.builder().models(List.of(model)).build());
        if (cars.isEmpty()) {
            throw new EntityNotFoundException(ModelDto.class);
        }
        cars.forEach(carRepository::delete);
    }

    @Override
    public void deleteSparePart(String name) {
        checkUser();
        Collection<SparePartDto> spareParts = sparePartRepository.find(List.of(name));
        if (spareParts.isEmpty()) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
        spareParts.forEach(sparePartRepository::deleteSparePart);
    }

    @Override
    public void deleteCarOrder(UUID id) {
        checkUser();
        Optional<CarOrderDto> carOrderDto = carOrderRepository.find(id);
        if (carOrderDto.isEmpty()) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
        carOrderRepository.delete(carOrderDto.get());
    }

    @Override
    public void deleteTestDriveOrder(UUID id) {
        checkUser();
        Optional<TestDriveDto> testDrive = testDriveRepository.find(id);
        if (testDrive.isEmpty()) {
            throw new EntityNotFoundException(TestDriveDto.class);
        }
        testDriveRepository.delete(testDrive.get());
    }

    @Override
    public void deleteConfiguredCarOrder(UUID id) {
        checkUser();
        Optional<ConfiguredCarOrderDto> carOrderDto = configuredCarOrderRepository.find(id);
        if (carOrderDto.isEmpty()) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
        configuredCarOrderRepository.delete(carOrderDto.get());
    }

    @Override
    public UserDto addUser(UserDto dto) {
        User user = UserMapper.fromDto(dto);
        return userRepository.add(UserMapper.toDto(user));
    }

    @Override
    public void deleteUser(UUID id) {
        checkUser();
        Optional<UserDto> userDto = userRepository.find(id);
        if (userDto.isEmpty()) {
            throw new EntityNotFoundException(UserDto.class);
        }
        userRepository.delete(userDto.get());
    }
}
