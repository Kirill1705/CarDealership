package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.CarDescription;
import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.car.parts.Money;
import ru.vikhrenko.core.car.parts.engine.Engine;
import ru.vikhrenko.core.spareparts.SparePart;

public interface CarBuilder {
    Car build();
}

