package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.engine.Engine;

public interface CarEngineBuilder {
    CarDescriptionBuilder withEngine(Engine engine);
}
