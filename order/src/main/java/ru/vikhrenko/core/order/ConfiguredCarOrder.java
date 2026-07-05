package ru.vikhrenko.core.order;

import lombok.Getter;
import ru.vikhrenko.Price;
import ru.vikhrenko.core.exception.ComponentAlreadyContainsException;
import ru.vikhrenko.core.exception.IncompatibleComponentException;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.SparePartDto;

import java.util.*;

public class ConfiguredCarOrder extends AbstractOrder {
    public static ConfiguredCarOrderBuilder builder() {
        return new Builder();
    }

    private final Collection<UUID> components;
    @Getter
    private final UUID id;
    @Getter
    private final UUID car;
    @Getter
    private final UUID client;
    @Getter
    private final Price price;

    public ConfiguredCarOrder(Collection<UUID> components, UUID car, UUID client, UUID uuid, Status status, Price price) {
        super(status);
        this.components = components;
        this.car = car;
        this.client = client;
        this.id = uuid;
        this.price = price;
    }

    public Collection<UUID> getComponents() {
        return Collections.unmodifiableCollection(components);
    }

    private static class Builder implements ConfiguredCarOrderBuilder, ConfiguredCarBuilder {
        private final List<SparePartDto> components = new ArrayList<>();
        private CarDto car;
        private UUID client;
        private UUID uuid;
        private Status status;

        @Override
        public ConfiguredCarBuilder withStatus(Status status) {
            this.status = status;
            return this;
        }

        @Override
        public ConfiguredCarBuilder withComponent(SparePartDto sparePart) {
            if (containsNode(sparePart.type())) {
                throw new ComponentAlreadyContainsException(sparePart);
            }
            if (!sparePart.models().contains(car.model())) {
                throw new IncompatibleComponentException(car.model(), sparePart);
            }
            components.add(sparePart);
            return this;
        }

        @Override
        public ConfiguredCarBuilder withComponents(Collection<SparePartDto> spareParts) {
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
            return new ConfiguredCarOrder(components.stream().map(SparePartDto::uuid).toList(), car.uuid(), client, uuid, status, calculatePrice());
        }

        private boolean containsNode(String type) {
            return components.stream()
                    .anyMatch(part -> part.type().equals(type));
        }

        @Override
        public ConfiguredCarBuilder withOrder(CarDto car, UUID client) {
            this.car = car;
            this.client = client;
            return this;
        }

        private Price calculatePrice() {
            Price result = new Price(car.price());
            for (SparePartDto part : components) {
                result = new Price(result.amount() + part.costDifference());
            }
            return result;
        }
    }
}
