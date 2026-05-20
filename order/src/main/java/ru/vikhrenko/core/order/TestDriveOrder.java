package ru.vikhrenko.core.order;

import lombok.Getter;

import java.util.Date;
import java.util.UUID;

@Getter
public class TestDriveOrder {
    private final UUID id;
    private final UUID client;
    private final Date date;
    private final UUID car;

    public TestDriveOrder(UUID id, UUID client, Date date, UUID car) {
        this.id = id;
        this.client = client;
        this.date = date;
        this.car = car;
    }

    public TestDriveOrder(UUID client, Date date, UUID car) {
        this(null, client, date, car);
    }
}
