package ru.vikhrenko.presentation.request.mapping;

import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.output.filter.BiFilter;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.presentation.request.CarFilterRequest;
import ru.vikhrenko.presentation.request.ModelRequest;

import java.util.List;

public class CarFilterRequestMapper {
    public static CarQuery toQuery(CarFilterRequest request) {
        List<ModelDto> models = null;
        if (request.models() != null) {
            models = request.models().stream().map(ModelRequest::toDto).toList();
        }
        return new CarQuery(
                request.uuids(),
                createFilter(request.minPrice(), request.maxPrice(), Integer.MIN_VALUE, Integer.MAX_VALUE),
                models,
                request.bodyTypes(),
                request.fuelTypes(),
                createFilter(request.minPower(), request.maxPower(), Integer.MIN_VALUE, Integer.MAX_VALUE),
                createFilter(request.minVolume(), request.maxVolume(), Integer.MIN_VALUE, Integer.MAX_VALUE),
                request.transmissionTypes(),
                request.driveTypes(),
                request.colors(),
                request.testDrive()
        );
    }

    private static <T extends Comparable<T>> BiFilter<T> createFilter(T min, T max, T minValue, T maxValue) {
        if (min == null && max == null)
            return null;
        if (min == null) {
            min = minValue;
        }
        if (max == null) {
            max = maxValue;
        }

        return new BiFilter<>(min, max);
    }
}
