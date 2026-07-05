package ru.vikhrenko.core.spareparts;

import lombok.Getter;
import lombok.Setter;
import ru.vikhrenko.core.car.parts.Model;

import java.util.Collection;
import java.util.UUID;

@Getter
public final class SparePart {
    @Setter
    private UUID uuid;
    private final SparePartType type;
    private final String name;
    private final Collection<Model> models;
    private final Surcharge costDifference;

    public SparePart(UUID uuid, SparePartType type, String name, Collection<Model> models, Surcharge costDifference) {
        this.uuid = uuid;
        this.type = type;
        this.name = name;
        this.models = models;
        this.costDifference = costDifference;
    }
}
