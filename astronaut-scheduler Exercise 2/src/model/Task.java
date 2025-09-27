package com.astronaut.scheduler.model;

import java.time.LocalTime;
import java.util.Objects;

public class Task implements Comparable<Task> {
    private final String description;
    private final LocalTime start;
    private final LocalTime end;
    private final PriorityLevel priority;
    private boolean completed;

    public Task(String description, LocalTime start, LocalTime end, PriorityLevel priority) {
        if (description == null || description.trim().isEmpty()) throw new IllegalArgumentException("description required");
        if (start == null || end == null) throw new IllegalArgumentException("start and end required");
        if (end.isBefore(start) || end.equals(start)) throw new IllegalArgumentException("end time must be after start time");
        this.description = description;
        this.start = start;
        this.end = end;
        this.priority = priority == null ? PriorityLevel.MEDIUM : priority;
        this.completed = false;
    }

    public String getDescription() { return description; }
    public java.time.LocalTime getStart() { return start; }
    public java.time.LocalTime getEnd() { return end; }
    public PriorityLevel getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public int compareTo(Task o) {
        int cmp = this.start.compareTo(o.start);
        if (cmp != 0) return cmp;
        return this.end.compareTo(o.end);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        Task task = (Task) o;
        return Objects.equals(description, task.description) &&
                Objects.equals(start, task.start) &&
                Objects.equals(end, task.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, start, end);
    }
}
