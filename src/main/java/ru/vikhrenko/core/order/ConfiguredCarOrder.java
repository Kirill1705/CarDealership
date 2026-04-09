package ru.vikhrenko.core.order;

import lombok.Getter;
import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.car.configured.ConfiguredCarBuilder;
import ru.vikhrenko.core.car.configured.ConfiguredCarOrderBuilder;
import ru.vikhrenko.core.car.parts.Price;
import ru.vikhrenko.core.exception.ComponentAlreadyContainsException;
import ru.vikhrenko.core.exception.IncompatibleComponentException;
import ru.vikhrenko.core.spareparts.SparePart;
import ru.vikhrenko.core.spareparts.SparePartType;

import java.util.*;

public class ConfiguredCarOrder extends AbstractOrder {
    public static ConfiguredCarOrderBuilder builder() {
        return new Builder();
    }

    private final Collection<SparePart> components;
    @Getter
    private final UUID id;
    @Getter
    private final Car car;
    @Getter
    private final UUID client;

    private ConfiguredCarOrder(Collection<SparePart> components, Car car, UUID client, UUID uuid, Status status) {
        super(status);
        this.components = components;
        this.car = car;
        this.client = client;
        this.id = uuid;
    }

    public Collection<SparePart> getComponents() {
        return Collections.unmodifiableCollection(components);
    }

    public Price calculatePrice() {
        Price result = new Price(car.getPrice().amount());
        for (SparePart part: components) {
            result = new Price(result.amount() + part.getCostDifference().amount());
        }
        return result;
    }

    private static class Builder implements ConfiguredCarOrderBuilder, ConfiguredCarBuilder {
        private final List<SparePart> components = new ArrayList<>();
        private Car car;
        private UUID client;
        private UUID uuid;
        private Status status;

        @Override
        public ConfiguredCarBuilder withStatus(Status status) {
            this.status = status;
            return this;
        }

        @Override
        public ConfiguredCarBuilder withComponent(SparePart sparePart) {
            if (containsNode(sparePart.getType())) {
                throw new ComponentAlreadyContainsException(sparePart);
            }
            if (!sparePart.getModels().contains(car.getModel())) {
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
        public ConfiguredCarBuilder withId(UUID uuid) {
            this.uuid = uuid;
            return this;
        }

        @Override
        public ConfiguredCarOrder build() {
            if (components.isEmpty()) {
                throw new RuntimeException("The components list is empty");
            }
            if (car == null || client == null) {
                throw new RuntimeException("Don't use reflection!");
            }
            return new ConfiguredCarOrder(components, car, client, uuid, status);
        }

        private boolean containsNode(SparePartType type) {
            return components.stream()
                    .anyMatch(part -> part.getType() == type);
        }

        @Override
        public ConfiguredCarBuilder withOrder(Car car, UUID client) {
            this.car = car;
            this.client = client;
            return this;
        }
    }
}
