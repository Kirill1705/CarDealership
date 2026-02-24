package ru.vikhrenko.core.ports.mapping;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

public final class ModelMapper {
    public static ModelDto toDto(Model model) {
        return new ModelDto(model.firmName(), model.modelName());
    }

    public static Model fromDto(ModelDto dto) {
        return new Model(dto.firmName(), dto.modelName());
    }
}
