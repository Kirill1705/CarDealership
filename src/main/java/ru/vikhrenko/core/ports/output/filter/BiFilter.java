package ru.vikhrenko.core.ports.output.filter;

import java.util.function.Predicate;

public class BiFilter<T extends Comparable<T>> implements Predicate<T> {
    private final T from;
    private final T to;

    public BiFilter(T from, T to) {
        this.from = from;
        this.to = to;
    }

    @Override
    public boolean test(T value) {
        return value.compareTo(from) >= 0 && value.compareTo(to) <= 0;
    }
}
