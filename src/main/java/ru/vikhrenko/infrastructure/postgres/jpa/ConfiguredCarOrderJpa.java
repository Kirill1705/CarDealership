package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "order_car_configured")
@Getter
@Setter
public class ConfiguredCarOrderJpa extends BaseJpaEntity{
    @OneToOne
    @JoinColumn(name = "order_id", unique = true)
    private CarOrderJpa order;

    @ManyToMany
    @JoinTable(
            name = "order_car_configured_parts",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "sparepart_id")
    )
    private List<SparePartJpa> components;

    @Column(name = "price")
    private int price;
}
