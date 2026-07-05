package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.infrastructure.postgres.jpa.CarOrderJpa;

import java.util.Collection;
import java.util.UUID;

@Repository
public interface CarOrderJpaRepository extends JpaRepository<CarOrderJpa, UUID> {
    Collection<CarOrderJpa> findByClient(UUID uuid);
}
