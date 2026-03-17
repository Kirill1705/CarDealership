package ru.vikhrenko.core.ports.output.query;

import lombok.Builder;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.output.filter.BiFilter;

import java.util.Collection;
import java.util.UUID;

@Builder
public record CarQuery(Collection<UUID> uuids,
                       BiFilter<Integer> price,
                       Collection<ModelDto> models,
                       Collection<String> bodyTypes,
                       Collection<String> fuelTypes,
                       BiFilter<Integer> power,
                       BiFilter<Integer> engineVolume,
                       Collection<String> transmissionType,
                       Collection<String> drive,
                       Collection<String> color,
                       Boolean testDrive) { }
