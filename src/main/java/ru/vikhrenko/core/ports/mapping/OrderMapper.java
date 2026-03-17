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
                    UserMapper.toDto(order.getClient()),
                    UserMapper.toDto(order.getManager()),
                    order.getStatus().name().toLowerCase()
                );
    }

    public static CarOrder fromDto(CarOrderDto dto) {
        CarOrder order = new CarOrder(
                dto.uuid(),
                CarMapper.fromDto(dto.car()),
                UserMapper.fromDto(dto.client()),
                UserMapper.fromDto(dto.manager()),
                Status.valueOf(dto.status().toUpperCase())
        );
        order.setStatus(Status.valueOf(dto.status().toUpperCase()));
        return order;
    }

    public static TestDriveDto toDto(TestDriveOrder order) {
        return new TestDriveDto(
                order.getId(),
                UserMapper.toDto(order.getClient()),
                CarMapper.toDto(order.getCar()),
                order.getDate().toInstant()
        );
    }

    public static TestDriveOrder fromDto(TestDriveDto dto) {
        return new TestDriveOrder(
                dto.uuid(),
                UserMapper.fromDto(dto.user()),
                Date.from(dto.date()),
                CarMapper.fromDto(dto.car())
        );
    }

    public static ConfiguredCarOrderDto toDto(ConfiguredCarOrder order) {
        return new ConfiguredCarOrderDto(
                order.getUuid(),
                toDto(order.getOrder()),
                order.getComponents().stream().map(SparePartMapper::toDto).toList(),
                order.calculatePrice().amount()
        );
    }

    public static ConfiguredCarOrder fromDto(ConfiguredCarOrderDto orderDto) {
        return ConfiguredCarOrder.builder()
                .withOrder(fromDto(orderDto.order()))
                .withId(orderDto.uuid())
                .withComponents(orderDto.components().stream().map(SparePartMapper::fromDto).toList())
                .withStatus(Status.valueOf(orderDto.order().status().toUpperCase()))
                .build();
    }
}
