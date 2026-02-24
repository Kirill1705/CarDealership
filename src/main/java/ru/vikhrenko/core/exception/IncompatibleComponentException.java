package ru.vikhrenko.core.exception;

import ru.vikhrenko.core.car.parts.Model;
import ru.vikhrenko.core.spareparts.SparePart;

public class IncompatibleComponentException extends DomainValidationException {
    private final Model model;
    private final SparePart component;
    public IncompatibleComponentException(Model model, SparePart component) {
        super("Component cannot be added to this car model");
        this.model = model;
        this.component = component;
    }

    public Model getModel() {
        return model;
    }

    public SparePart getComponent() {
        return component;
    }
}
