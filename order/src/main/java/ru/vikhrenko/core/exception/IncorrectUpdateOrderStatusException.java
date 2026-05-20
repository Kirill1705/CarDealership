package ru.vikhrenko.core.exception;

public class IncorrectUpdateOrderStatusException extends RuntimeException {
    public IncorrectUpdateOrderStatusException() {
        super("Cannot update status of order");
    }

    public IncorrectUpdateOrderStatusException(String cause) {
        super(cause);
    }
}
