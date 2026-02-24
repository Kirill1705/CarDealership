package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Collection;

public record SparePartDto(String type,
                           String name,
                           int price,
                           Collection<ModelDto> models) { }
