package ru.vikhrenko.core.exception;

public class EntityNotFoundException extends RuntimeException {
    private final Class<?> type;
    public EntityNotFoundException(Class<?> type) {
        super("Entity of type " + type + " not found");
        this.type = type;
    }

    public Class<?> getType() {
        return type;
    }
}
