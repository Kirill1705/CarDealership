package ru.vikhrenko.core.car.configured;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.car.parts.Price;
import ru.vikhrenko.core.exception.ComponentAlreadyContainsException;
import ru.vikhrenko.core.exception.IncompatibleComponentException;
import ru.vikhrenko.core.spareparts.SparePart;
import ru.vikhrenko.core.spareparts.SparePartType;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ConfiguredCar {
    public static ConfiguredCarCarBuilder builder() {
        return new Builder();
    }

    private final Collection<SparePart> components;
    private final Car car;

    private ConfiguredCar(Collection<SparePart> components, Car car) {
        this.components = components;
        this.car = car;
    }

    public Car getCar() {
        return car;
    }

    public Collection<SparePart> getComponents() {
        return Collections.unmodifiableCollection(components);
    }

    public Price calculatePrice() {
        Price result = new Price(car.getPrice().amount());
        for (SparePart part: components) {
            result = new Price(result.amount() + part.costDifference().amount());
        }
        return result;
    }

    private static class Builder implements ConfiguredCarCarBuilder, ConfiguredCarBuilder {
        private final List<SparePart> components = new ArrayList<>();

        private Car car;

        @Override
        public ConfiguredCarBuilder withComponent(SparePart sparePart) {
            if (containsNode(sparePart.type())) {
                throw new ComponentAlreadyContainsException(sparePart);
            }
            if (!sparePart.models().contains(car.getModel())) {
                throw new IncompatibleComponentException(car.getModel(), sparePart);
            }
            components.add(sparePart);
            return this;
        }

        @Override
        public ConfiguredCarBuilder withComponents(Collection<SparePart> spareParts) {
            spareParts.forEach(this::withComponent);
            return this;
        }

        @Override
        public ConfiguredCar build() {
            if (components.isEmpty()) {
                throw new RuntimeException("The components list is empty");
            }
            if (car == null) {
                throw new RuntimeException("Don't use reflection!");
            }
            return new ConfiguredCar(components, car);
        }

        @Override
        public ConfiguredCarBuilder withCar(Car car) {
            this.car = car;
            return this;
        }

        private boolean containsNode(SparePartType type) {
            return components.stream()
                    .anyMatch(part -> part.type() == type);
        }
    }
}
