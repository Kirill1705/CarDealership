package ru.vikhrenko.core.order;

import ru.vikhrenko.dto.SparePartDto;

import java.util.Collection;
import java.util.UUID;

public interface ConfiguredCarBuilder {
    ConfiguredCarBuilder withStatus(Status status);

    ConfiguredCarBuilder withComponent(SparePartDto sparePart);

    ConfiguredCarBuilder withComponents(Collection<SparePartDto> spareParts);

    ConfiguredCarBuilder withId(UUID uuid);

    ConfiguredCarOrder build();
}
