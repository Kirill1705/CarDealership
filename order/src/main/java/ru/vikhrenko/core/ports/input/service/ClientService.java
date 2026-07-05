package ru.vikhrenko.core.ports.input.service;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

public interface ClientService {
    CarOrderDto issueCarOrder(UUID carId);

    ConfiguredCarOrderDto issueConfiguredCarOrder(UUID carId, Collection<UUID> components);

    TestDriveDto issueTestDrive(UUID carId, Date date);
}
