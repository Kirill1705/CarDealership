package ru.vikhrenko.core.order;

import lombok.Getter;

import java.util.UUID;

public class CarOrder extends AbstractOrder {
    @Getter
    private final UUID id;
    @Getter
    private final UUID carId;
    @Getter
    private final UUID client;
    @Getter
    private final int price;

    public CarOrder(UUID id, UUID carId, UUID client, Status status, int price) {
        super(status);
        this.id = id;
        this.carId = carId;
        this.client = client;
        this.price = price;
    }

    public CarOrder(UUID carId, UUID client, int price) {
        this(null, carId, client, null, price);
    }
}
