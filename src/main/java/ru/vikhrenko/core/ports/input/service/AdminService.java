package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;

public interface AdminService extends UserService{
    void deleteCar(ModelDto model);
    void deleteSparePart(String name);
    void deleteCarOrder(long id);
    void deleteTestDriveOrder(long id);
    void deleteConfiguredCarOrder(long id);
    void addUser(UserDto dto);
    void deleteUser(String id);
}
