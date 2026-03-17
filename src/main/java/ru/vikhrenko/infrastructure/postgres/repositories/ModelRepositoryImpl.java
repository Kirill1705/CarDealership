package ru.vikhrenko.infrastructure.postgres.repositories;

import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.output.repository.ModelRepository;
import ru.vikhrenko.infrastructure.postgres.mapping.ModelMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.ModelJpaRepository;

import java.util.Optional;

@Repository
public class ModelRepositoryImpl implements ModelRepository {
    private final ModelMapper mapper;
    private final ModelJpaRepository repository;

    public ModelRepositoryImpl(ModelMapper mapper, ModelJpaRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    @Override
    public Optional<ModelDto> find(ModelDto dto) {
        return repository.findByFirmNameAndModelName(dto.firmName(), dto.modelName()).map(mapper::toDto);
    }

    @Override
    public ModelDto add(ModelDto modelDto) {
        return mapper.toDto(repository.save(mapper.toJpa(modelDto)));
    }
}
