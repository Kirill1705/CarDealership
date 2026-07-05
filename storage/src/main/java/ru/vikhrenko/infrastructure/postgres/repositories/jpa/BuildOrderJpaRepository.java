package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.BuildOrderJpa;

import java.util.UUID;

public interface BuildOrderJpaRepository extends JpaRepository<BuildOrderJpa, UUID> {
}
