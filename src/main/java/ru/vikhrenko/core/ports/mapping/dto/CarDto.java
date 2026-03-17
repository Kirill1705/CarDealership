package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record CarDto(UUID uuid,
                     String engineType,
                     int engineVolume,
                     int power,
                     String bodyType,
                     String driveType,
                     String transmissionType,
                     String color,
                     ModelDto model,
                     int price,
                     boolean testDrive)
{ }
