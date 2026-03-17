package ru.vikhrenko.infrastructure.postgres.repositories;

import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.SparePartDto;
import ru.vikhrenko.core.ports.output.repository.SparePartRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.SparePartJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.SparePartMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.SparePartJpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Repository
public class SparePartRepositoryImpl implements SparePartRepository {
    private final SparePartJpaRepository repository;
    private final SparePartMapper mapper;

    public SparePartRepositoryImpl(SparePartJpaRepository repository, SparePartMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<SparePartDto> find(UUID id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public Collection<SparePartDto> find(Collection<String> names) {
        return names.stream()
                .map(name -> repository.findByName(name).getFirst())
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public Collection<SparePartDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public SparePartDto addSparePart(SparePartDto sparePart) {
        return mapper.toDto(repository.save(mapper.toJpa(sparePart)));
    }

    @Override
    public void deleteSparePart(SparePartDto sparePartDto) {
        SparePartJpa jpa = repository.findById(sparePartDto.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }
}
