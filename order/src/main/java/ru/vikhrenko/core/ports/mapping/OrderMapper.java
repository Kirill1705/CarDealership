package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.Price;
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
                order.getCarId(),
                order.getClient(),
                order.getStatus().name().toLowerCase(),
                order.getPrice()
        );
    }

    public static CarOrder fromDto(CarOrderDto dto) {
        CarOrder order = new CarOrder(
                dto.uuid(),
                dto.carId(),
                dto.client(),
                Status.valueOf(dto.status().toUpperCase()),
                dto.price()
        );
        order.setStatus(Status.valueOf(dto.status().toUpperCase()));
        return order;
    }

    public static TestDriveDto toDto(TestDriveOrder order) {
        return new TestDriveDto(
                order.getId(),
                order.getClient(),
                order.getCar(),
                order.getDate().toInstant()
        );
    }

    public static TestDriveOrder fromDto(TestDriveDto dto) {
        return new TestDriveOrder(
                dto.uuid(),
                dto.user(),
                Date.from(dto.date()),
                dto.carId()
        );
    }

    public static ConfiguredCarOrderDto toDto(ConfiguredCarOrder order) {
        return new ConfiguredCarOrderDto(
                order.getId(),
                order.getCar(),
                order.getClient(),
                order.getComponents(),
                order.getPrice().amount(),
                order.getStatus().name().toLowerCase()
        );
    }

    public static ConfiguredCarOrder fromDto(ConfiguredCarOrderDto orderDto) {
        return new ConfiguredCarOrder(
                orderDto.components(),
                orderDto.carId(),
                orderDto.client(),
                orderDto.uuid(),
                Status.valueOf(orderDto.status().toUpperCase()),
                new Price(orderDto.price())
        );
    }
}
