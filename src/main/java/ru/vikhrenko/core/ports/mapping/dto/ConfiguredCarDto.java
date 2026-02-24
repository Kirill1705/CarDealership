package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Collection;

public record ConfiguredCarDto(CarDto carDto, int price, Collection<SparePartDto> components) {
}
