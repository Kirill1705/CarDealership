package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "order_car_configured")
@Getter
@Setter
public class ConfiguredCarOrderJpa extends BaseJpaEntity{
    @ManyToOne(optional = false)
    @JoinColumn(name = "car_id")
    private CarJpa car;

    @Column(name = "status")
    private String status;

    @Column(name = "client_id")
    private UUID client;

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
