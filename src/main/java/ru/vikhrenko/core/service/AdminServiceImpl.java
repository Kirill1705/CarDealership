package ru.vikhrenko.core.service;

import ru.vikhrenko.core.exception.EntityNotFoundException;
import ru.vikhrenko.core.ports.input.service.AdminService;
import ru.vikhrenko.core.ports.mapping.UserMapper;
import ru.vikhrenko.core.ports.mapping.dto.*;
import ru.vikhrenko.core.ports.output.query.*;
import ru.vikhrenko.core.ports.output.repository.*;
import ru.vikhrenko.core.role.Role;
import ru.vikhrenko.core.role.User;

import java.util.List;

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
        if (!carRepository.delete(CarQuery.builder().models(List.of(model)).build())) {
            throw new EntityNotFoundException(ModelDto.class);
        }
    }

    @Override
    public void deleteSparePart(String name) {
        checkUser();
        if (!sparePartRepository.deleteSparePart(SparePartQuery.builder().names(List.of(name)).build())) {
            throw new EntityNotFoundException(SparePartDto.class);
        }
    }

    @Override
    public void deleteCarOrder(long id) {
        checkUser();
        if (!carOrderRepository.delete(CarOrderQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(CarOrderDto.class);
        }
    }

    @Override
    public void deleteTestDriveOrder(long id) {
        checkUser();
        if (!testDriveRepository.delete(TestDriveQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(TestDriveQuery.class);
        }
    }

    @Override
    public void deleteConfiguredCarOrder(long id) {
        checkUser();
        if (!configuredCarOrderRepository.delete(CarOrderQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(ConfiguredCarOrderDto.class);
        }
    }

    @Override
    public void addUser(UserDto dto) {
        User user = UserMapper.fromDto(dto);
        userRepository.add(UserMapper.toDto(user));
    }

    @Override
    public void deleteUser(String id) {
        checkUser();
        if (!userRepository.delete(UserQuery.builder().ids(List.of(id)).build())) {
            throw new EntityNotFoundException(UserDto.class);
        }
    }
}
