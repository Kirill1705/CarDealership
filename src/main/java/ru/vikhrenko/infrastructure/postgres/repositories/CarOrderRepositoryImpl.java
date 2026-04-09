package ru.vikhrenko.infrastructure.postgres.repositories;

import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.output.repository.CarOrderRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.CarOrderJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.OrderMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.CarOrderJpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CarOrderRepositoryImpl implements CarOrderRepository {
    private final OrderMapper mapper;
    private final CarOrderJpaRepository repository;

    public CarOrderRepositoryImpl(CarOrderJpaRepository repository, OrderMapper mapper) {
        this.mapper = mapper;
        this.repository = repository;
    }

    @Override
    public Optional<CarOrderDto> find(UUID id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public Collection<CarOrderDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Collection<CarOrderDto> findByClientId(UUID uuid) {
        return repository.findByClient(uuid).stream().map(mapper::toDto).toList();
    }

    @Override
    public CarOrderDto add(CarOrderDto order) {
        return mapper.toDto(repository.save(mapper.toJpa(order)));
    }

    @Override
    public void delete(CarOrderDto order) {
        CarOrderJpa jpa = repository.findById(order.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }
}
