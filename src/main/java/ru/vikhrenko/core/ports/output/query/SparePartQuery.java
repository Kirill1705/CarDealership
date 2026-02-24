package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

import java.util.Collection;

@Builder
public record SparePartQuery(Collection<String> names, Collection<ModelDto> models) {

}
