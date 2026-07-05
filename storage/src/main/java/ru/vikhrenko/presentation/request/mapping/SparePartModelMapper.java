package ru.vikhrenko.presentation.request.mapping;

import ru.vikhrenko.dto.SparePartDto;
import ru.vikhrenko.presentation.request.SparePartModel;

public class SparePartModelMapper {
    public static SparePartModel toModel(SparePartDto dto) {
        return new SparePartModel(dto.uuid(), dto.name());
    }
}
