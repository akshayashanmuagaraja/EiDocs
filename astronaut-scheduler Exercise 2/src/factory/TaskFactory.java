package com.astronaut.scheduler.factory;

import com.astronaut.scheduler.model.Task;
import com.astronaut.scheduler.model.PriorityLevel;
import com.astronaut.scheduler.exception.InvalidTimeException;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TaskFactory {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    public static Task createTask(String description, String start, String end, PriorityLevel priority) {
        if (description == null || description.trim().isEmpty()) throw new IllegalArgumentException("description required");
        LocalTime s = parseTime(start);
        LocalTime e = parseTime(end);
        return new Task(description.trim(), s, e, priority);
    }

    private static LocalTime parseTime(String t) {
        if (t == null) throw new InvalidTimeException("time cannot be null");
        try {
            return LocalTime.parse(t.trim(), FORMAT);
        } catch (DateTimeParseException ex) {
            throw new InvalidTimeException("Invalid time format. Use HH:mm (24-hour)", ex);
        }
    }
}
