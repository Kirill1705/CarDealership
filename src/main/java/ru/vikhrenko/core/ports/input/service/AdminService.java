package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;

import java.util.UUID;

public interface AdminService extends UserService{
    void deleteCar(ModelDto model);
    void deleteSparePart(String name);
    void deleteCarOrder(UUID id);
    void deleteTestDriveOrder(UUID id);
    void deleteConfiguredCarOrder(UUID id);
    UserDto addUser(UserDto dto);
    void deleteUser(UUID id);
}
