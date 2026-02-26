package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.role.User;

import java.util.Date;

public class TestDriveOrder extends AbstractOrder {
    private final long id;
    private final User client;
    private final Date date;
    private final Car car;

    public TestDriveOrder(long id, User client, Date date, Car car) {
        this.id = id;
        this.client = client;
        this.date = date;
        this.car = car;
    }

    public TestDriveOrder(User client, Date date, Car car) {
        this(-1, client, date, car);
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

    public long getId() {
        return id;
    }
}
