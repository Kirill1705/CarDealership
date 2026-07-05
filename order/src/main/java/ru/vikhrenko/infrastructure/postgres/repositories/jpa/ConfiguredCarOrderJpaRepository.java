package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.infrastructure.postgres.jpa.ConfiguredCarOrderJpa;

import java.util.Collection;
import java.util.UUID;

@Repository
public interface ConfiguredCarOrderJpaRepository extends JpaRepository<ConfiguredCarOrderJpa, UUID> {
    Collection<ConfiguredCarOrderJpa> findByClient(UUID uuid);
}
