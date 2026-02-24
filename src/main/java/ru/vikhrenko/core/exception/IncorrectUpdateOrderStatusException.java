package ru.vikhrenko.core.exception;

public class IncorrectUpdateOrderStatusException extends DomainValidationException {
    public IncorrectUpdateOrderStatusException() {
        super("Cannot update status of order");
    }
}
