package ru.vikhrenko.core.exception;

import lombok.Getter;
import ru.vikhrenko.dto.SparePartDto;

@Getter
public class ComponentAlreadyContainsException extends RuntimeException {
    private final SparePartDto component;

    public ComponentAlreadyContainsException(SparePartDto component) {
        super("Component of given type has already contains in the carId");
        this.component = component;
    }

}
