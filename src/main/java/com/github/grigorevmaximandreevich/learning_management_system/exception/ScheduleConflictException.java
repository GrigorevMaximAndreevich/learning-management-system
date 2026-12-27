package com.github.grigorevmaximandreevich.learning_management_system.exception;

public class ScheduleConflictException extends RuntimeException {
    public ScheduleConflictException(String message) {
        super(message);
    }
}
