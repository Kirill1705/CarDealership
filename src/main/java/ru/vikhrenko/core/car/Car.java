package ru.vikhrenko.core.car;

import ru.vikhrenko.core.car.parts.CarDescription;
import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.car.parts.Price;
import ru.vikhrenko.core.car.parts.engine.Engine;

public class Car {
    public static CarPriceBuilder builder() {
        return new Builder();
    }

    private final Price price;
    private final Model model;
    private final Engine engine;
    private final CarDescription description;

    private Car(Price price, Model model, Engine engine, CarDescription description) {
        this.price = price;
        this.model = model;
        this.engine = engine;
        this.description = description;
    }

    public Model getModel() {
        return model;
    }

    public Engine getEngine() {
        return engine;
    }

    public CarDescription getDescription() {
        return description;
    }

    public Price getPrice() {
        return price;
    }

    private static class Builder implements CarBuilder, CarDescriptionBuilder, CarEngineBuilder, CarModelBuilder, CarPriceBuilder {
        private Price price;
        private Model model;
        private Engine engine;
        private CarDescription description;

        @Override
        public Car build() {
            return new Car(price, model, engine, description);
        }

        @Override
        public CarBuilder withDescription(CarDescription description) {
            this.description = description;
            return this;
        }

        @Override
        public CarDescriptionBuilder withEngine(Engine engine) {
            this.engine = engine;
            return this;
        }

        @Override
        public CarEngineBuilder withModel(Model model) {
            this.model = model;
            return this;
        }

        @Override
        public CarModelBuilder withPrice(Price price) {
            this.price = price;
            return this;
        }
    }
}
