package ru.vikhrenko.exception;

public class BrokerException extends RuntimeException {
    public BrokerException() {
        super("Some problem with message broker");
    }
}
