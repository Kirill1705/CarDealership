package ru.vikhrenko.core.exception;

import ru.vikhrenko.core.spareparts.SparePart;

public class ComponentAlreadyContainsException extends DomainValidationException {
    private final SparePart component;
    public ComponentAlreadyContainsException(SparePart component) {
        super("Component of given type has already contains in the car");
        this.component = component;
    }

    public SparePart getComponent() {
        return component;
    }
}
