package ru.vikhrenko.infrastructure.inmemory.repository;

import ru.vikhrenko.core.ports.output.filter.Filter;

import java.util.Collection;

public enum QueryProcessor {
    VALUE;
    public <T> boolean check(T value, Collection<T> expected) {
        if (expected == null) {
            return true;
        }
        return expected.contains(value);
    }

    public <T extends Comparable<T>> boolean check(Filter<T> filter, T value) {
        if (filter == null) {
            return true;
        }
        return filter.check(value);
    }
}
