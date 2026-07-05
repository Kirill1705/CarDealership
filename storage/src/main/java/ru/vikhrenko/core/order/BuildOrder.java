package ru.vikhrenko.core.order;


import lombok.Getter;

import java.util.Collection;
import java.util.UUID;

@Getter
public class BuildOrder {
    private final UUID uuid;
    private BuildOrderStatus status;
    private final UUID sourceOrderId;
    private final UUID carId;
    private final Collection<UUID> components;

    public BuildOrder(UUID uuid, BuildOrderStatus status, UUID sourceOrderId, UUID carId, Collection<UUID> components) {
        this.uuid = uuid;
        this.status = status;
        this.sourceOrderId = sourceOrderId;
        this.carId = carId;
        this.components = components;
    }

    public BuildOrder(UUID sourceOrderId, UUID carId, Collection<UUID> components) {
        this(null, BuildOrderStatus.CREATED, sourceOrderId, carId, components);
    }

    public void approve() {
        status = BuildOrderStatus.ASSEMBLED;
    }

    public void reject() {
        status = BuildOrderStatus.FAIL;
    }
}
