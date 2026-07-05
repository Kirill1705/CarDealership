package ru.vikhrenko.infrastructure.postgres.repositories;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import ru.vikhrenko.core.ports.output.filter.BiFilter;

import java.util.Collection;
import java.util.List;

public enum QueryProcessor {
    VALUE;

    public <T extends Comparable<T>> void predicate(BiFilter<T> filter, CriteriaBuilder builder, Path<T> path, List<Predicate> predicates) {
        if (filter == null) {
            return;
        }
        predicates.add(builder.and(builder.greaterThanOrEqualTo(path, filter.from()), builder.lessThanOrEqualTo(path, filter.to())));
    }

    public <T> void predicate(Collection<T> expected, Path<T> path, List<Predicate> predicates) {
        if (expected == null || expected.isEmpty()) {
            return;
        }
        predicates.add(path.in(expected));
    }

    public <T> void predicateExact(T expected, Path<T> path, List<Predicate> predicates, CriteriaBuilder builder) {
        if (expected == null) {
            return;
        }
        predicates.add(builder.equal(path, expected));
    }
}
