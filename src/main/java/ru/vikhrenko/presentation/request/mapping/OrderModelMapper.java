package ru.vikhrenko.presentation.request.mapping;

import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.presentation.request.CarOrderModel;

public class OrderModelMapper {
    public static CarOrderModel mapOrder(CarOrderDto dto) {
        return new CarOrderModel(dto.uuid(), dto.client(), dto.manager(), dto.car().uuid(), null, dto.car().price(), dto.status());
    }

    public static CarOrderModel mapConfiguredOrder(ConfiguredCarOrderDto dto) {
        return new CarOrderModel(dto.uuid(), dto.order().client(), dto.order().manager(), dto.order().car().uuid(), dto.components()
                .stream()
                .map(SparePartModelMapper::toModel)
                .toList(), dto.price(), dto.order().status());
    }
}
