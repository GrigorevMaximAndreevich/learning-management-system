package com.github.grigorevmaximandreevich.learning_management_system.exception;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
