package ru.vikhrenko.presentation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.vikhrenko.core.exception.*;

import java.rmi.AlreadyBoundException;
import java.util.Map;

@RestControllerAdvice
public class AppExceptionHandler {
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(EntityNotFoundException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({AlreadyBoundException.class, ComponentAlreadyContainsException.class})
    public ResponseEntity<Map<String, String>> alreadyContains(Exception e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<Map<String, String>> unauthorized(UnauthorizedException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<Map<String, String>> validation(DomainValidationException e) {
        return parseError(e.getLocalizedMessage(), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler({IncompatibleClassChangeError.class, IncorrectUpdateOrderStatusException.class})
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
