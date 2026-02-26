package ru.vikhrenko.core.ports.mapping.dto;

import java.util.Collection;

public record SparePartDto(String type,
                           String name,
                           int costDifference,
                           Collection<ModelDto> models) { }
