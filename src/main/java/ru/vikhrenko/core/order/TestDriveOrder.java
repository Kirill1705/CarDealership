package ru.vikhrenko.core.order;

import lombok.Getter;
import ru.vikhrenko.core.car.Car;

import java.util.Date;
import java.util.UUID;

@Getter
public class TestDriveOrder {
    private final UUID id;
    private final UUID client;
    private final Date date;
    private final Car car;

    public TestDriveOrder(UUID id, UUID client, Date date, Car car) {
        this.id = id;
        this.client = client;
        this.date = date;
        this.car = car;
    }

    public TestDriveOrder(UUID client, Date date, Car car) {
        this(null, client, date, car);
    }
}
