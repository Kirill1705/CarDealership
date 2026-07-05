package ru.vikhrenko.core.exception;

public class StorageServiceUnavailableException extends RuntimeException {
    public StorageServiceUnavailableException() {
        super("To perform this operation run storage service");
    }
}
