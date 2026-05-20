package ru.vikhrenko.core.car;

import ru.vikhrenko.Price;

public interface CarPriceBuilder {
    CarModelBuilder withPrice(Price price);
}
