package ru.vikhrenko.infrastructure.postgres.repositories.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.infrastructure.postgres.jpa.UserJpa;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserJpaRepository extends JpaRepository<UserJpa, UUID> {
    List<UserJpa> findByRole(String role);
}
