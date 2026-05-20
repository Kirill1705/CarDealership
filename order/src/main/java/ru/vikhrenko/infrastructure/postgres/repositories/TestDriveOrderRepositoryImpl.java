package ru.vikhrenko.infrastructure.postgres.repositories;

import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.ports.output.repository.TestDriveRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.TestDriveOrderJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.OrderMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.TestDriveOrderJpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TestDriveOrderRepositoryImpl implements TestDriveRepository {
    private final TestDriveOrderJpaRepository repository;
    private final OrderMapper mapper;

    public TestDriveOrderRepositoryImpl(TestDriveOrderJpaRepository repository, OrderMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<TestDriveDto> find(UUID id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public Collection<TestDriveDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Collection<TestDriveDto> findByClientId(UUID uuid) {
        return repository.findByUser(uuid).stream().map(mapper::toDto).toList();
    }

    @Override
    public TestDriveDto add(TestDriveDto order) {
        return mapper.toDto(repository.save(mapper.toJpa(order)));
    }

    @Override
    public void delete(TestDriveDto order) {
        TestDriveOrderJpa jpa = repository.findById(order.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }
}
