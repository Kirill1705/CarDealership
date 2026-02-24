package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.Money;

public interface CarPriceBuilder {
    CarModelBuilder withPrice(Money price);
}
