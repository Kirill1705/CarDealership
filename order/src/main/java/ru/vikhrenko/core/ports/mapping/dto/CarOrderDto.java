package ru.vikhrenko.core.ports.mapping.dto;

import java.util.UUID;

public record CarOrderDto(UUID uuid,
                          UUID carId,
                          UUID client,
                          String status,
                          int price) {
}
