package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "order_test_drive")
@Getter
@Setter
public class TestDriveOrderJpa extends BaseJpaEntity{
    @ManyToOne(optional = false)
    @JoinColumn(name = "client_id")
    private UserJpa user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "car_id")
    private CarJpa car;

    @Column(name = "date")
    private Instant date;
}
