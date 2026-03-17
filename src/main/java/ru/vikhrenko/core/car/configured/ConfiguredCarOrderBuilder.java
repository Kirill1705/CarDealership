package ru.vikhrenko.core.car.configured;

import ru.vikhrenko.core.order.CarOrder;

public interface ConfiguredCarOrderBuilder {
    ConfiguredCarBuilder withOrder(CarOrder order);
}
