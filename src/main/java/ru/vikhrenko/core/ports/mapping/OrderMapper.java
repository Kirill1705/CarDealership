package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.Status;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.role.User;

import java.time.Instant;
import java.util.Date;

public final class OrderMapper {
    public static CarOrderDto toDto(CarOrder order) {
        return new CarOrderDto(
                order.getId(),
                order.getStatus().name(),
                CarMapper.toDto(order.getCar()),
                UserMapper.toDto(order.getClient()),
                UserMapper.toDto(order.getManager())
        );
    }

    public static CarOrder fromDto(CarOrderDto dto) {
        CarOrder order = new CarOrder(
                dto.id(),
                CarMapper.fromDto(dto.carDto()),
                UserMapper.fromDto(dto.clientId()),
                UserMapper.fromDto(dto.managerId())
        );
        order.setStatus(Status.valueOf(dto.status().toUpperCase()));
        return order;
    }

    public static TestDriveDto toDto(TestDriveOrder order) {
        return new TestDriveDto(
                order.getId(),
                UserMapper.toDto(order.getClient()),
                order.getDate().toString(),
                CarMapper.toDto(order.getCar())
        );
    }

    public static TestDriveOrder fromDto(TestDriveDto dto) {
        return new TestDriveOrder(
                dto.id(),
                UserMapper.fromDto(dto.clientId()),
                Date.from(Instant.parse(dto.date())),
                CarMapper.fromDto(dto.carDto())
        );
    }

    public static ConfiguredCarOrderDto toDto(ConfiguredCarOrder order) {
        return new ConfiguredCarOrderDto(
                order.getId(),
                order.getStatus().name(),
                CarMapper.toDto(order.getCar()),
                UserMapper.toDto(order.getClient()),
                UserMapper.toDto(order.getManager())
        );
    }

    public static ConfiguredCarOrder fromDto(ConfiguredCarOrderDto orderDto) {
        return new ConfiguredCarOrder(
                orderDto.id(),
                CarMapper.fromDto(orderDto.carDto()),
                UserMapper.fromDto(orderDto.clientId()),
                UserMapper.fromDto(orderDto.managerId())
        );
    }
}
