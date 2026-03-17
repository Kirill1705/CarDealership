package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record CarOrderDto(UUID uuid,
                          CarDto car,
                          UserDto client,
                          UserDto manager,
                          String status) { }
