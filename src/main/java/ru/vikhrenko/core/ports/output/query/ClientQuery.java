package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;

import java.util.Collection;

@Builder
public record ClientQuery(Collection<String> ids) {
}
