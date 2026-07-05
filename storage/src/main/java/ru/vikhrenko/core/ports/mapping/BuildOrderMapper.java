package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.order.BuildOrder;
import ru.vikhrenko.core.order.BuildOrderStatus;
import ru.vikhrenko.core.ports.mapping.dto.BuildOrderDto;

public class BuildOrderMapper {
    public static BuildOrder fromDto(BuildOrderDto dto) {
        return new BuildOrder(
                dto.uuid(),
                BuildOrderStatus.valueOf(dto.status().toUpperCase()),
                dto.orderId(),
                dto.carId(),
                dto.components()
        );
    }

    public static BuildOrderDto toDto(BuildOrder order) {
        return new BuildOrderDto(
                order.getUuid(),
                order.getSourceOrderId(),
                order.getStatus().name().toLowerCase(),
                order.getCarId(),
                order.getComponents()
        );
    }
}
