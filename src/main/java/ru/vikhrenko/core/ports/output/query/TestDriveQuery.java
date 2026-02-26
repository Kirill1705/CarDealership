package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;

import java.time.Instant;
import java.util.Collection;
import java.util.function.Predicate;

@Builder
public record TestDriveQuery(
        Collection<Long> ids,
        Collection<String> clientIds,
        Predicate<Instant> date
) {
}
