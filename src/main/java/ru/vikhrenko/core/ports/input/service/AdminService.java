package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

import java.util.UUID;

public interface AdminService {
    void deleteCar(ModelDto model);
    void deleteSparePart(UUID uuid);
    void deleteCarOrder(UUID id);
    void deleteTestDriveOrder(UUID id);
    void deleteConfiguredCarOrder(UUID id);
}
