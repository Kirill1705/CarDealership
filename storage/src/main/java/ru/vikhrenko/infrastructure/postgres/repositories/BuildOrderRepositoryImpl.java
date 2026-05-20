package ru.vikhrenko.infrastructure.postgres.repositories;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;
import ru.vikhrenko.core.ports.output.repository.BuildOrderRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.BuildOrderJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.BuildOrderMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.BuildOrderJpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class BuildOrderRepositoryImpl implements BuildOrderRepository {
    private final BuildOrderMapper mapper;
    private final BuildOrderJpaRepository repository;

    @Override
    public Optional<BuildOrderDto> find(UUID uuid) {
        return repository.findById(uuid).map(mapper::toDto);
    }

    @Override
    public Collection<BuildOrderDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public BuildOrderDto add(BuildOrderDto dto) {
        return mapper.toDto(repository.save(mapper.toJpa(dto)));
    }

    @Override
    public void delete(BuildOrderDto dto) {
        BuildOrderJpa jpa = repository.findById(dto.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }
}
