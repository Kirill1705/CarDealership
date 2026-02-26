package ru.vikhrenko.core.spareparts;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.car.parts.Money;

import java.util.Collection;

public record SparePart(SparePartType type, String name, Collection<Model> models, Money costDifference) { }
