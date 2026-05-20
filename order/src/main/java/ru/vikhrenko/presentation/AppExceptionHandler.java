package ru.vikhrenko.presentation;

import jakarta.servlet.UnavailableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.vikhrenko.core.exception.IncompatibleComponentException;
import ru.vikhrenko.core.exception.IncorrectUpdateOrderStatusException;
import ru.vikhrenko.core.exception.StorageServiceUnavailableException;
import ru.vikhrenko.exception.DomainValidationException;
import ru.vikhrenko.exception.EntityNotFoundException;
import ru.vikhrenko.exception.UnauthorizedException;

import java.util.Map;

@RestControllerAdvice
public class AppExceptionHandler {
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(EntityNotFoundException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<Map<String, String>> unauthorized(UnauthorizedException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(StorageServiceUnavailableException.class)
    public ResponseEntity<Map<String, String>> storageUnavailable(StorageServiceUnavailableException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.SERVICE_UNAVAILABLE);
    }

    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<Map<String, String>> validation(DomainValidationException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler({IncompatibleComponentException.class, IncorrectUpdateOrderStatusException.class})
    public ResponseEntity<Map<String, String>> incompatibleComponent(Exception e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<Map<String, String>> securityException(SecurityException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.FORBIDDEN);
    }

    private ResponseEntity<Map<String, String>> parseError(String error, HttpStatus status) {
        return ResponseEntity
                .status(status)
                .body(Map.of("error", error));
    }
}
