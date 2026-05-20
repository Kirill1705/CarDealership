package ru.vikhrenko.core.car;

import lombok.Getter;
import lombok.Setter;
import ru.vikhrenko.core.car.parts.CarDescription;
import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.Price;
import ru.vikhrenko.core.car.parts.engine.Engine;

import java.util.UUID;

public class Car {
    public static ru.vikhrenko.core.car.CarPriceBuilder builder() {
        return new Builder();
    }

    @Getter
    private final Price price;
    @Getter
    @Setter
    private Model model;
    @Getter
    private final Engine engine;
    @Getter
    private final CarDescription description;
    @Getter
    @Setter
    private UUID uuid;
    @Getter
    private boolean testDrive;

    private Car(Price price, Model model, Engine engine, CarDescription description, UUID uuid, boolean testDrive) {
        this.price = price;
        this.model = model;
        this.engine = engine;
        this.description = description;
        this.uuid = uuid;
        this.testDrive = testDrive;
    }

    public void setEnableTestDrive(boolean enabled) {
        this.testDrive = enabled;
    }

    private static class Builder implements CarBuilder, CarDescriptionBuilder, CarEngineBuilder, CarModelBuilder, CarPriceBuilder {
        private Price price;
        private Model model;
        private Engine engine;
        private CarDescription description;
        private UUID uuid;
        private boolean testDrive = true;

        @Override
        public CarBuilder withUUID(UUID uuid) {
            this.uuid = uuid;
            return this;
        }

        @Override
        public CarBuilder testDrive(boolean enabled) {
            testDrive = enabled;
            return this;
        }

        @Override
        public Car build() {
            return new Car(price, model, engine, description, uuid, testDrive);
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
