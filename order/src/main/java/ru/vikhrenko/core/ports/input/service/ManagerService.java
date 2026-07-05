package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;

import java.util.Collection;
import java.util.UUID;

public interface ManagerService {
    Collection<CarOrderDto> showCarOrders();

    Collection<ConfiguredCarOrderDto> showConfiguredCarOrders();

    Collection<TestDriveDto> showTestDriveOrders();

    CarOrderDto process(UUID uuid, boolean force);

    ConfiguredCarOrderDto processConfigured(UUID uuid, boolean force);

    CarOrderDto cancel(UUID uuid);

    ConfiguredCarOrderDto cancelConfigured(UUID uuid);
}
