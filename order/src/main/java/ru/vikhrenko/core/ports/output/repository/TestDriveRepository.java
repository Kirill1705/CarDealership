package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TestDriveRepository {
    Optional<TestDriveDto> find(UUID id);

    Collection<TestDriveDto> findAll();

    Collection<TestDriveDto> findByClientId(UUID uuid);

    TestDriveDto add(TestDriveDto order);

    void delete(TestDriveDto order);
}
