package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.Price;

public interface CarPriceBuilder {
    CarModelBuilder withPrice(Price price);
}
