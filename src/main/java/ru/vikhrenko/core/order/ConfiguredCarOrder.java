package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.car.configured.ConfiguredCar;
import ru.vikhrenko.core.car.configured.ConfiguredCarBuilder;
import ru.vikhrenko.core.order.status.IssuedStatus;
import ru.vikhrenko.core.role.Client;
import ru.vikhrenko.core.role.Manager;

import java.util.Date;

public class ConfiguredCarOrder extends AbstractOrder {
    private final long id;
    private final ConfiguredCar car;
    private final Client client;
    private final Manager manager;

    public ConfiguredCarOrder(long id, ConfiguredCar car, Client client, Manager manager) {
        this.id = id;
        this.car = car;
        this.client = client;
        this.manager = manager;
    }

    public ConfiguredCarOrder(ConfiguredCar car, Client client, Manager manager) {
        this(-1, car, client, manager);
    }

    public ConfiguredCar getCar() {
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
