package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.car.configured.ConfiguredCar;
import ru.vikhrenko.core.car.parts.*;
import ru.vikhrenko.core.car.parts.engine.Engine;
import ru.vikhrenko.core.car.parts.engine.EngineType;
import ru.vikhrenko.core.car.parts.engine.EngineVolume;
import ru.vikhrenko.core.car.parts.engine.Power;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ConfiguredCarDto;
import ru.vikhrenko.core.spareparts.SparePart;

import javax.swing.*;
import java.awt.*;

public final class CarMapper {
    public static CarDto toDto(Car car) {
        return new CarDto(
                car.getEngine().type().name(),
                car.getEngine().volume().value(),
                car.getEngine().power().value(),
                car.getDescription().carBody().name(),
                car.getDescription().drive().name(),
                car.getDescription().transmission().name(),
                car.getDescription().color().name(),
                ModelMapper.toDto(car.getModel()),
                car.getPrice().amount()
        );
    }

    public static Car fromDto(CarDto dto) {
        var builder = Car.builder()
                .withPrice(new Money(dto.price()))
                .withModel(ModelMapper.fromDto(dto.model()))
                .withEngine(new Engine(
                        EngineType.valueOf(dto.engineType().toUpperCase()),
                        new EngineVolume(dto.engineVolume()),
                        new Power(dto.power())
                ))
                .withDescription(new CarDescription(
                        CarBodyType.valueOf(dto.bodyType().toUpperCase()),
                        DriveType.valueOf(dto.driveType().toUpperCase()),
                        TransmissionType.valueOf(dto.transmissionType().toUpperCase()),
                        CarColor.valueOf(dto.color().toUpperCase())
                ));
        return builder.build();
    }

    public static ConfiguredCarDto toDto(ConfiguredCar configuredCar) {
        return new ConfiguredCarDto(
                toDto(configuredCar.getCar()),
                configuredCar.calculatePrice().amount(),
                configuredCar.getComponents().stream()
                        .map(SparePartMapper::toDto)
                        .toList()
        );
    }

    public static ConfiguredCar fromDto(ConfiguredCarDto configuredCarDto) {
        return ConfiguredCar.builder()
                .withCar(fromDto(configuredCarDto.carDto()))
                .withComponents(configuredCarDto.components().stream()
                        .map(SparePartMapper::fromDto)
                        .toList())
                .build();
    }
}
