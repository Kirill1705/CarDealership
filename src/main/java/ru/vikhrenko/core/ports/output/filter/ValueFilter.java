package ru.vikhrenko.core.ports.output.filter;

import java.util.Collection;
import java.util.function.Predicate;

public class ValueFilter<T extends Comparable<T>> implements Predicate<T> {
    private final Collection<T> values;

    public ValueFilter(Collection<T> values) {
        this.values = values;
    }

    @Override
    public boolean test(T value) {
        return values.contains(value);
    }
}
