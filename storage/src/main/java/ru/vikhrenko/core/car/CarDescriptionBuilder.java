package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.CarDescription;

public interface CarDescriptionBuilder {
    CarBuilder withDescription(CarDescription description);
}
