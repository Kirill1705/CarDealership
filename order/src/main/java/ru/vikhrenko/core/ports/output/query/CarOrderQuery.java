package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;

import java.util.Collection;

@Builder
public record CarOrderQuery(
        Collection<Long> ids,
        Collection<String> clientIds,
        Collection<String> managerIds,
        Collection<String> statuses
) {
}
