package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.infrastructure.postgres.jpa.TestDriveOrderJpa;

import java.util.UUID;

@Repository
public interface TestDriveOrderJpaRepository extends JpaRepository<TestDriveOrderJpa, UUID> {
}
