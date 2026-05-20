package ru.vikhrenko.core.exception;

import lombok.Getter;
import ru.vikhrenko.dto.ModelDto;
import ru.vikhrenko.dto.SparePartDto;

@Getter
public class IncompatibleComponentException extends RuntimeException {
    private final ModelDto model;
    private final SparePartDto component;

    public IncompatibleComponentException(ModelDto model, SparePartDto component) {
        super("Component cannot be added to this carId model");
        this.model = model;
        this.component = component;
    }

}
