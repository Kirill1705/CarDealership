package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record CarOrderDto(UUID uuid,
                          CarDto car,
                          UUID client,
                          String status) { }
