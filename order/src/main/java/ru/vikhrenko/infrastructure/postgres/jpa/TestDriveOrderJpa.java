package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import ru.vikhrenko.dto.CarDto;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_test_drive")
@Getter
@Setter
public class TestDriveOrderJpa extends BaseJpaEntity{
    @Column(name = "client_id")
    private UUID user;

    @Column(name = "car_id")
    private UUID carId;

    @Column(name = "date")
    private Instant date;
}