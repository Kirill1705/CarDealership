package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.infrastructure.postgres.jpa.SparePartJpa;

import java.util.List;
import java.util.UUID;

@Repository
public interface SparePartJpaRepository extends JpaRepository<SparePartJpa, UUID> {
    List<SparePartJpa> findByName(String name);
}
