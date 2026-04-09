package ru.vikhrenko.core.order;

import lombok.Getter;
import ru.vikhrenko.core.car.Car;

import java.util.UUID;

public class CarOrder extends AbstractOrder {
    @Getter
    private final UUID id;
    @Getter
    private final Car car;
    @Getter
    private final UUID client;
    public CarOrder(UUID id, Car car, UUID client, Status status) {
        super(status);
        this.id = id;
        this.car = car;
        this.client = client;
    }

    public CarOrder(Car car, UUID client) {
        this(null, car, client, null);
    }
}
