package ru.vikhrenko.core.ports.output.filter;

public record BiFilter<T extends Comparable<T>>(T from, T to) {
}
