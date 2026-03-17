package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "order_car")
@Getter
@Setter
public class CarOrderJpa extends BaseJpaEntity{
    @ManyToOne(optional = false)
    @JoinColumn(name = "car_id")
    private CarJpa car;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id")
    private UserJpa client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "manager_id")
    private UserJpa manager;

    @Column(name = "status")
    private String status;
}
