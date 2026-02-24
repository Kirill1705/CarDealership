package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;
import ru.vikhrenko.core.ports.output.filter.Filter;

import java.time.Instant;
import java.util.Collection;

@Builder
public record TestDriveQuery(
        Collection<Long> ids,
        Collection<String> clientIds,
        Filter<Instant> date
) {
}
