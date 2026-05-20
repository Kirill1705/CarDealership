package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "sparepart")
@Getter
@Setter
public class SparePartJpa extends BaseJpaEntity {
    @ManyToMany()
    @JoinTable(
            name = "sparepart_model",
            joinColumns = @JoinColumn(name = "sparepart_id"),
            inverseJoinColumns = @JoinColumn(name = "model_id")
    )
    private List<ModelJpa> models;

    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "cost_difference", nullable = false)
    private int costDifference;
}
