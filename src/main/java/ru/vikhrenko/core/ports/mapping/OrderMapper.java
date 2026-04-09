package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.Status;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;

import java.util.Date;

public final class OrderMapper {
    public static CarOrderDto toDto(CarOrder order) {
        return new CarOrderDto(
                    order.getId(),
                    CarMapper.toDto(order.getCar()),
                    order.getClient(),
                    order.getStatus().name().toLowerCase()
                );
    }

    public static CarOrder fromDto(CarOrderDto dto) {
        CarOrder order = new CarOrder(
                dto.uuid(),
                CarMapper.fromDto(dto.car()),
                dto.client(),
                Status.valueOf(dto.status().toUpperCase())
        );
        order.setStatus(Status.valueOf(dto.status().toUpperCase()));
        return order;
    }

    public static TestDriveDto toDto(TestDriveOrder order) {
        return new TestDriveDto(
                order.getId(),
                order.getClient(),
                CarMapper.toDto(order.getCar()),
                order.getDate().toInstant()
        );
    }

    public static TestDriveOrder fromDto(TestDriveDto dto) {
        return new TestDriveOrder(
                dto.uuid(),
                dto.user(),
                Date.from(dto.date()),
                CarMapper.fromDto(dto.car())
        );
    }

    public static ConfiguredCarOrderDto toDto(ConfiguredCarOrder order) {
        return new ConfiguredCarOrderDto(
                order.getId(),
                CarMapper.toDto(order.getCar()),
                order.getClient(),
                order.getComponents().stream().map(SparePartMapper::toDto).toList(),
                order.calculatePrice().amount(),
                order.getStatus().name().toLowerCase()
        );
    }

    public static ConfiguredCarOrder fromDto(ConfiguredCarOrderDto orderDto) {
        return ConfiguredCarOrder.builder()
                .withOrder(CarMapper.fromDto(orderDto.car()), orderDto.client())
                .withId(orderDto.uuid())
                .withComponents(orderDto.components().stream().map(SparePartMapper::fromDto).toList())
                .withStatus(Status.valueOf(orderDto.status().toUpperCase()))
                .build();
    }
}
