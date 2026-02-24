package ru.vikhrenko.core.exception;

public class EntityAlreadyContainsException extends RuntimeException {
    private final Object object;
    public EntityAlreadyContainsException(Object object) {
        super("Object " + object + " already contains");
        this.object = object;
    }

    public Object getObject() {
        return object;
    }
}
