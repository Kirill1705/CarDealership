package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.order.CarOrder;
import ru.vikhrenko.core.order.ConfiguredCarOrder;
import ru.vikhrenko.core.order.TestDriveOrder;
import ru.vikhrenko.core.ports.mapping.dto.CarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarOrderDto;
import ru.vikhrenko.core.ports.mapping.dto.TestDriveDto;
import ru.vikhrenko.core.role.Client;
import ru.vikhrenko.core.role.Manager;

import java.time.Instant;
import java.util.Date;

public final class OrderMapper {
    public static CarOrderDto toDto(CarOrder order) {
        return new CarOrderDto(
                order.getId(),
                StatusMapper.toDto(order.getStatus()),
                CarMapper.toDto(order.getCar()),
                order.getClient().id(),
                order.getManager().id()
        );
    }

    public static CarOrder fromDto(CarOrderDto dto) {
        CarOrder order = new CarOrder(
                dto.id(),
                CarMapper.fromDto(dto.carDto()),
                new Client(dto.clientId()),
                new Manager(dto.managerId())
        );
        order.setStatus(StatusMapper.fromDto(dto.status(), order));
        return order;
    }

    public static TestDriveDto toDto(TestDriveOrder order) {
        return new TestDriveDto(
                order.getId(),
                order.getClient().id(),
                order.getDate().toString(),
                CarMapper.toDto(order.getCar())
        );
    }

    public static TestDriveOrder fromDto(TestDriveDto dto) {
        return new TestDriveOrder(
                dto.id(),
                new Client(dto.clientId()),
                Date.from(Instant.parse(dto.date())),
                CarMapper.fromDto(dto.carDto())
        );
    }

    public static ConfiguredCarOrderDto toDto(ConfiguredCarOrder order) {
        return new ConfiguredCarOrderDto(
                order.getId(),
                StatusMapper.toDto(order.getStatus()),
                CarMapper.toDto(order.getCar()),
                order.getClient().id(),
                order.getManager().id()
        );
    }

    public static ConfiguredCarOrder fromDto(ConfiguredCarOrderDto orderDto) {
        return new ConfiguredCarOrder(
                orderDto.id(),
                CarMapper.fromDto(orderDto.carDto()),
                new Client(orderDto.clientId()),
                new Manager(orderDto.managerId())
        );
    }
}
