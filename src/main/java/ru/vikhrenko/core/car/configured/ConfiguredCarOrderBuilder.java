package ru.vikhrenko.core.car.configured;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.order.CarOrder;

import java.util.UUID;

public interface ConfiguredCarOrderBuilder {
    ConfiguredCarBuilder withOrder(Car car, UUID client);
}
