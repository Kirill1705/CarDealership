package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "\"user\"")
@Getter
@Setter
public class UserJpa extends BaseJpaEntity{
    @Column(name = "role")
    private String role;
}
