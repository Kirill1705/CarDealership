package ru.vikhrenko.core.car.configured;

import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.Status;
import ru.vikhrenko.core.spareparts.SparePart;

import java.util.Collection;
import java.util.UUID;

public interface ConfiguredCarBuilder {
    ConfiguredCarBuilder withStatus(Status status);
    ConfiguredCarBuilder withComponent(SparePart sparePart);
    ConfiguredCarBuilder withComponents(Collection<SparePart> spareParts);
    ConfiguredCarBuilder withId(UUID uuid);
    ConfiguredCarOrder build();
}
