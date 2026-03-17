package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.infrastructure.postgres.jpa.CarJpa;

import java.util.UUID;

@Repository
public interface CarJpaRepository extends JpaRepository<CarJpa, UUID>, JpaSpecificationExecutor<CarJpa> {

}
