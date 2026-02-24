package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.order.status.IssuedStatus;
import ru.vikhrenko.core.role.Client;

import java.util.Date;

public class TestDriveOrder extends AbstractOrder {
    private final long id;
    private final Client client;
    private final Date date;
    private final Car car;

    public TestDriveOrder(long id, Client client, Date date, Car car) {
        this.id = id;
        this.client = client;
        this.date = date;
        this.car = car;
    }

    public TestDriveOrder(Client client, Date date, Car car) {
        this(-1, client, date, car);
    }

    public Client getClient() {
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
