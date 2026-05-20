package ru.vikhrenko.core.ports.output.rest;

import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.SparePartDto;

import java.util.UUID;

public interface StorageService {
    SparePartDto getSparePart(UUID uuid);
    CarDto getCar(UUID uuid);
}
