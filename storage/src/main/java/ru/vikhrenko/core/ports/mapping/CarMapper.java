package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.Price;
import ru.vikhrenko.core.car.Car;
import ru.vikhrenko.core.car.parts.*;
import ru.vikhrenko.core.car.parts.engine.Engine;
import ru.vikhrenko.core.car.parts.engine.EngineType;
import ru.vikhrenko.core.car.parts.engine.EngineVolume;
import ru.vikhrenko.core.car.parts.engine.Power;
import ru.vikhrenko.dto.CarDto;

public final class CarMapper {
    public static CarDto toDto(Car car) {
        return new CarDto(
                car.getUuid(),
                car.getEngine().type().name().toLowerCase(),
                car.getEngine().volume().value(),
                car.getEngine().power().value(),
                car.getDescription().carBody().name().toLowerCase(),
                car.getDescription().drive().name().toLowerCase(),
                car.getDescription().transmission().name().toLowerCase(),
                car.getDescription().color().name().toLowerCase(),
                ModelMapper.toDto(car.getModel()),
                car.getPrice().amount(),
                car.isTestDrive()
        );
    }

    public static Car fromDto(CarDto dto) {
        var builder = Car.builder()
                .withPrice(new Price(dto.price()))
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
                ))
                .withUUID(dto.uuid())
                .testDrive(dto.testDrive());
        return builder.build();
    }
}
