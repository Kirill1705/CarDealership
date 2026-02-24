package ru.vikhrenko.core.ports.output.repository;

import ru.vikhrenko.core.ports.output.query.ClientQuery;

import java.util.Collection;

public interface ClientRepository {
    Collection<String> find(ClientQuery query);
    void add(String id);
}
