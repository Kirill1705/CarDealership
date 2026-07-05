package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "order_car")
@Getter
@Setter
public class CarOrderJpa extends BaseJpaEntity{
    @Column(name = "car_id")
    private UUID carId;

    @Column(name = "client_id")
    private UUID client;

    @Column(name = "status")
    private String status;

    @Column(name = "price")
    private Integer price;
}