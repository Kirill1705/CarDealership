package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.mapping.dto.UserDto;
import ru.vikhrenko.core.ports.output.query.UserQuery;
import ru.vikhrenko.core.ports.output.repository.UserRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {
    private final List<UserDto> entities = new ArrayList<>();
    @Override
    public Collection<UserDto> find(UserQuery query) {
        return entities.stream()
                .filter(entity ->
                    QueryProcessor.VALUE.check(entity.id(), query.ids()) &&
                    QueryProcessor.VALUE.check(entity.role(), query.roles()))
                .toList();
    }

    @Override
    public void add(UserDto userDto) {
        entities.add(userDto);
    }

    @Override
    public boolean delete(UserQuery query) {
        return entities.addAll(find(query));
    }
}
