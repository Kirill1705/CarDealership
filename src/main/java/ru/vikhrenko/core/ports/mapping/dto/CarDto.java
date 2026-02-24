package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Collection;

public record CarDto(String engineType,
                     int engineVolume,
                     int power,
                     String bodyType,
                     String driveType,
                     String transmissionType,
                     String color,
                     ModelDto model,
                     int price)
{ }
