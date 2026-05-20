package ru.vikhrenko.core.ports.input.service;

import java.util.UUID;

public interface AdminService {
    void deleteTestDriveOrder(UUID id);

    void deleteConfiguredCarOrder(UUID id);

    void deleteCarOrder(UUID id);
}
