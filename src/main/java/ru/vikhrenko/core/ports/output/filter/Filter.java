package ru.vikhrenko.core.ports.output.filter;

public interface Filter<T extends Comparable<T>> {
    boolean check(T value);
}
