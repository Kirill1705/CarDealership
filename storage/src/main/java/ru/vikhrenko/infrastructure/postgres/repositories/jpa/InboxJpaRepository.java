package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.InboxJpa;
import ru.vikhrenko.infrastructure.postgres.jpa.OutboxMessageJpa;

import java.util.List;

public interface InboxJpaRepository extends JpaRepository<InboxJpa, String> {
}
