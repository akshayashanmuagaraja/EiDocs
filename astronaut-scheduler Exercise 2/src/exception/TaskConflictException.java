package com.astronaut.scheduler.exception;

public class TaskConflictException extends Exception {
    private final String conflictingTaskName;

    public TaskConflictException(String message, String conflictingTaskName) {
        super(message);
        this.conflictingTaskName = conflictingTaskName;
    }

    public String getConflictingTaskName() { return conflictingTaskName; }
}
