package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.role.Client;
import ru.vikhrenko.core.role.Manager;

public class CarOrder extends AbstractOrder {
    private final long id;
    private final Car car;
    private final Client client;
    private final Manager manager;

    public CarOrder(long id, Car car, Client client, Manager manager) {
        this.id = id;
        this.car = car;
        this.client = client;
        this.manager = manager;
    }

    public CarOrder(Car car, Client client, Manager manager) {
        this(-1, car, client, manager);
    }

    public Car getCar() {
        return car;
    }

    public Client getClient() {
        return client;
    }

    public Manager getManager() {
        return manager;
    }

    public long getId() {
        return id;
    }
}
