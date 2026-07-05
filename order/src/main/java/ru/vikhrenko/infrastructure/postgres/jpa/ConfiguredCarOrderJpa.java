package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "order_car_configured")
@Getter
@Setter
public class ConfiguredCarOrderJpa extends BaseJpaEntity{
    @Column(name = "car_id")
    private UUID carId;

    @Column(name = "status")
    private String status;

    @Column(name = "client_id")
    private UUID client;

    @ElementCollection
    @CollectionTable(
            name = "order_car_configured_parts",
            joinColumns = @JoinColumn(name = "order_id")
    )
    @Column(name = "sparepart_id")
    private List<UUID> components = new ArrayList<>();

    @Column(name = "price")
    private int price;
}