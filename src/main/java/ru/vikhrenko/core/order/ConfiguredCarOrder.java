package ru.vikhrenko.core.order;

import ru.vikhrenko.core.car.configured.ConfiguredCar;
import ru.vikhrenko.core.role.User;

public class ConfiguredCarOrder extends AbstractOrder {
    private final long id;
    private final ConfiguredCar car;
    private final User client;
    private final User manager;

    public ConfiguredCarOrder(long id, ConfiguredCar car, User client, User manager) {
        this.id = id;
        this.car = car;
        this.client = client;
        this.manager = manager;
    }

    public ConfiguredCarOrder(ConfiguredCar car, User client, User manager) {
        this(-1, car, client, manager);
    }

    public ConfiguredCar getCar() {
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
