package ru.vikhrenko.core.car.parts.engine;

public record EngineVolume(int value) {
    public EngineVolume {
        if (value <= 0) {
            throw new RuntimeException("engine volume should be greater then zero");
        }
    }
}
