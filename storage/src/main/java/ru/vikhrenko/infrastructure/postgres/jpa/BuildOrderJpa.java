package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "build_order")
@Getter
@Setter
public class BuildOrderJpa extends BaseJpaEntity{
    @Column(name = "car_id")
    private UUID carId;

    @Column(name = "status")
    private String status;

    @Column(name = "order_id")
    private UUID orderId;

    @ElementCollection
    @CollectionTable(
            name = "build_order_sparepart",
            joinColumns = @JoinColumn(name = "build_order_id")
    )
    @Column(name = "sparepart_id")
    private List<UUID> components = new ArrayList<>();
}