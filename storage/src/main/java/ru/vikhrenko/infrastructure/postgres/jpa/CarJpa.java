package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "car")
@Getter
@Setter
public class CarJpa extends BaseJpaEntity {
    @Column(name = "engine_type", nullable = false)
    private String engineType;

    @Column(name = "engine_volume", nullable = false)
    private int engineVolume;

    @Column(name = "power", nullable = false)
    private int power;

    @Column(name = "body_type", nullable = false)
    private String bodyType;

    @Column(name = "drive_type", nullable = false)
    private String driveType;

    @Column(name = "transmission_type", nullable = false)
    private String transmissionType;

    @Column(name = "color", nullable = false)
    private String color;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "test_drive", nullable = false)
    private boolean testDrive;

    @ManyToOne(optional = false)
    @JoinColumn(name = "model")
    private ModelJpa model;
}
