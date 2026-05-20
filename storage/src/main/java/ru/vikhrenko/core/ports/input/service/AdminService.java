package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.dto.ModelDto;

import java.util.UUID;

public interface AdminService {
    void deleteCar(ModelDto model);

    void deleteSparePart(UUID uuid);

    void deleteBuildOrder(UUID uuid);
}
