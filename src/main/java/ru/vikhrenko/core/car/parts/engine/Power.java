package ru.vikhrenko.core.car.parts.engine;

public record Power(int value) {
    public Power {
        if (value <= 0) {
            throw new RuntimeException("Power should be greater then zero");
        }
    }
}
