package ru.vikhrenko.core.car.configured;

import ru.vikhrenko.core.spareparts.SparePart;

import java.util.Collection;

public interface ConfiguredCarBuilder {
    ConfiguredCarBuilder withComponent(SparePart sparePart);
    ConfiguredCarBuilder withComponents(Collection<SparePart> spareParts);
    ConfiguredCar build();
}
