package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "order_car")
@Getter
@Setter
public class CarOrderJpa extends BaseJpaEntity{
    @ManyToOne(optional = false)
    @JoinColumn(name = "car_id")
    private CarJpa car;

    @Column(name = "client_id")
    private UUID client;

    @Column(name = "status")
    private String status;
}
