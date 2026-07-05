package ru.vikhrenko.infrastructure.postgres.repositories;

import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.output.repository.ConfiguredCarOrderRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.ConfiguredCarOrderJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.OrderMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.ConfiguredCarOrderJpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ConfiguredCarOrderRepositoryImpl implements ConfiguredCarOrderRepository {
    private final OrderMapper mapper;
    private final ConfiguredCarOrderJpaRepository repository;

    public ConfiguredCarOrderRepositoryImpl(OrderMapper mapper, ConfiguredCarOrderJpaRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    @Override
    public Optional<ConfiguredCarOrderDto> find(UUID id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public Collection<ConfiguredCarOrderDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Collection<ConfiguredCarOrderDto> findByClientId(UUID uuid) {
        return repository.findByClient(uuid).stream().map(mapper::toDto).toList();
    }

    @Override
    public ConfiguredCarOrderDto add(ConfiguredCarOrderDto order) {
        return mapper.toDto(repository.save(mapper.toJpa(order)));
    }

    @Override
    public void delete(ConfiguredCarOrderDto order) {
        ConfiguredCarOrderJpa jpa = repository.findById(order.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }
}

