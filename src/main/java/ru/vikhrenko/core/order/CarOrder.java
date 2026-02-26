package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.role.User;

public class CarOrder extends AbstractOrder {
    private final long id;
    private final Car car;
    private final User client;
    private final User manager;

    public CarOrder(long id, Car car, User client, User manager) {
        this.id = id;
        this.car = car;
        this.client = client;
        this.manager = manager;
    }

    public CarOrder(Car car, User client, User manager) {
        this(-1, car, client, manager);
    }

    public Car getCar() {
        return car;
    }

    public User getClient() {
        return client;
    }

    public User getManager() {
        return manager;
    }

    public long getId() {
        return id;
    }
}
