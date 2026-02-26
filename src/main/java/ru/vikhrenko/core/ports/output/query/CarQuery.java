package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

import java.util.Collection;
import java.util.function.Predicate;

@Builder
public record CarQuery(Predicate<Integer> price,
                       Collection<ModelDto> models,
                       Collection<String> bodyTypes,
                       Collection<String> fuelTypes,
                       Predicate<Integer> power,
                       Predicate<Integer> engineVolume,
                       Collection<String> transmissionType,
                       Collection<String> drive,
                       Collection<String> color) { }
