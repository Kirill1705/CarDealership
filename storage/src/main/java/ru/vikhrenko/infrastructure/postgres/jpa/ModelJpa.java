package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "model")
@Getter
@Setter
public class ModelJpa extends BaseJpaEntity {
    @Column(name = "firm_name", nullable = false)
    private String firmName;

    @Column(name = "model_name", nullable = false)
    private String modelName;
}
