package ru.vikhrenko.infrastructure.inmemory.repository;

import java.util.Collection;
import java.util.function.Predicate;

public enum QueryProcessor {
    VALUE;
    public <T> boolean check(T value, Collection<T> expected) {
        if (expected == null) {
            return true;
        }
        return expected.contains(value);
    }

    public <T extends Comparable<T>> boolean check(Predicate<T> filter, T value) {
        if (filter == null) {
            return true;
        }
        return filter.test(value);
    }
}
