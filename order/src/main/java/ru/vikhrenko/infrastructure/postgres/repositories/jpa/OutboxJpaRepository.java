package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.OutboxMessageJpa;

import java.util.List;
import java.util.UUID;

public interface OutboxJpaRepository extends JpaRepository<OutboxMessageJpa, UUID> {
    List<OutboxMessageJpa> findBySentFalse();
}
