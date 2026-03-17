package ru.vikhrenko.infrastructure.postgres.repositories;

import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.core.ports.output.repository.UserRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.UserJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.UserMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.UserJpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final UserJpaRepository repository;
    private final UserMapper mapper;

    public UserRepositoryImpl(UserJpaRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<UserDto> find(UUID id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public Collection<UserDto> findByRole(String role) {
        return repository.findByRole(role).stream().map(mapper::toDto).toList();
    }

    @Override
    public UserDto add(UserDto userDto) {
        return mapper.toDto(repository.save(mapper.toJpa(userDto)));
    }

    @Override
    public void delete(UserDto userDto) {
        UserJpa jpa = repository.findById(userDto.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }
}
