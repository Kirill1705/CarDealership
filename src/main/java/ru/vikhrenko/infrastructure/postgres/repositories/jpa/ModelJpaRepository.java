package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.ModelJpa;

import java.util.Optional;
import java.util.UUID;

public interface ModelJpaRepository extends JpaRepository<ModelJpa, UUID> {
    Optional<ModelJpa> findByFirmNameAndModelName(String firmName, String modelName);
}