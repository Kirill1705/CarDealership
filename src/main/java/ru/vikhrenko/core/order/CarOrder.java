package ru.vikhrenko.core.order;

import lombok.Getter;
import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.role.User;

import java.util.UUID;

public class CarOrder extends AbstractOrder {
    private final UUID id;
    @Getter
    private final Car car;
    @Getter
    private final User client;
    @Getter
    private final User manager;

    public CarOrder(UUID id, Car car, User client, User manager, Status status) {
        super(status);
        this.id = id;
        this.car = car;
        this.client = client;
        this.manager = manager;
    }

    public CarOrder(Car car, User client, User manager) {
        this(null, car, client, manager, null);
    }

    public UUID getId() {
        return id;
    }
}
