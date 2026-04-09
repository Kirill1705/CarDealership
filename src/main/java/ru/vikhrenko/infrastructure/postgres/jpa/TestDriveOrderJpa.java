package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_test_drive")
@Getter
@Setter
public class TestDriveOrderJpa extends BaseJpaEntity{
    @Column(name = "client_id")
    private UUID user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "car_id")
    private CarJpa car;

    @Column(name = "date")
    private Instant date;
}
