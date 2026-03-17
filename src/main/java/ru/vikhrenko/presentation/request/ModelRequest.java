package ru.vikhrenko.presentation.request;

import jakarta.validation.constraints.NotBlank;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;

public record ModelRequest(
        @NotBlank String firmName,
        @NotBlank String modelName
) {
    public ModelDto toDto() {
        return new ModelDto(null, firmName, modelName);
    }
}
