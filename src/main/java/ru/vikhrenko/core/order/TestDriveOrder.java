package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.role.User;

import java.util.Date;
import java.util.UUID;

public class TestDriveOrder {
    private final UUID id;
    private final User client;
    private final Date date;
    private final Car car;

    public TestDriveOrder(UUID id, User client, Date date, Car car) {
        this.id = id;
        this.client = client;
        this.date = date;
        this.car = car;
    }

    public TestDriveOrder(User client, Date date, Car car) {
        this(null, client, date, car);
    }

    public User getClient() {
        return client;
    }

    public Date getDate() {
        return date;
    }

    public Car getCar() {
        return car;
    }

    public UUID getId() {
        return id;
    }
}
