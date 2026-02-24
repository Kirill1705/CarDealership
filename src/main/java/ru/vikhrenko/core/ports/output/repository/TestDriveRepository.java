package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.ports.output.query.TestDriveQuery;

import java.util.Collection;

public interface TestDriveRepository {
    Collection<TestDriveDto> find(TestDriveQuery query);
    long add(TestDriveDto order);
    boolean delete(TestDriveQuery query);
}
