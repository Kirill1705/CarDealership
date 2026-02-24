package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.output.filter.Filter;

import java.util.Collection;

@Builder
public record CarQuery(Filter<Integer> price,
                       Collection<ModelDto> models,
                       Collection<String> bodyTypes,
                       Collection<String> fuelTypes,
                       Filter<Integer> power,
                       Filter<Integer> engineVolume,
                       Collection<String> transmissionType,
                       Collection<String> drive,
                       Collection<String> color) { }
