package ru.vikhrenko.core.car;

import java.util.UUID;

public interface CarBuilder {
    CarBuilder withUUID(UUID uuid);

    CarBuilder testDrive(boolean enabled);

    Car build();
}

