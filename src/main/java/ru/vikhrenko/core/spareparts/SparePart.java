package ru.vikhrenko.core.spareparts;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.car.parts.Price;

import java.util.Collection;

public record SparePart(SparePartType type, String name, Collection<Model> models, Surcharge costDifference) { }
