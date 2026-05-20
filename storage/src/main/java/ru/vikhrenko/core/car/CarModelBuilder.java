package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.Model;

public interface CarModelBuilder {
    CarEngineBuilder withModel(Model model);
}
