package ru.vikhrenko.core.ports.output.filter;

import java.util.Collection;

public class ValueFilter<T extends Comparable<T>> implements Filter<T> {
    private final Collection<T> values;

    public ValueFilter(Collection<T> values) {
        this.values = values;
    }

    @Override
    public boolean check(T value) {
        return values.contains(value);
    }
}
