package ru.vikhrenko.core.order;

import ru.vikhrenko.dto.CarDto;

import java.util.UUID;

public interface ConfiguredCarOrderBuilder {
    ConfiguredCarBuilder withOrder(CarDto car, UUID client);
}
