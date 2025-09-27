package com.astronaut.scheduler.manager;

import com.astronaut.scheduler.model.Task;
import com.astronaut.scheduler.model.PriorityLevel;
import com.astronaut.scheduler.observer.TaskObserver;
import com.astronaut.scheduler.exception.TaskConflictException;
import com.astronaut.scheduler.exception.TaskNotFoundException;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
import com.astronaut.scheduler.util.LogUtil;

public class ScheduleManager {
    private static final Logger LOGGER = LogUtil.getLogger(ScheduleManager.class.getName());
    private static final ScheduleManager INSTANCE = new ScheduleManager();

    // sorted by start time then end time
    private final NavigableSet<Task> tasks = new TreeSet<>();
    private final List<TaskObserver> observers = new CopyOnWriteArrayList<>();

    private ScheduleManager() {}

    public static ScheduleManager getInstance() {
        return INSTANCE;
    }

    public synchronized void addTask(Task t) throws TaskConflictException {
        if (t == null) throw new IllegalArgumentException("task cannot be null");
        // check overlap
        Task conflicting = findConflict(t.getStart(), t.getEnd());
        if (conflicting != null) {
            notifyObserversConflict(t, conflicting);
            throw new TaskConflictException("Task conflicts with existing task", conflicting.getDescription());
        }
        tasks.add(t);
        LOGGER.info("Task added: " + t.getDescription());
        notifyObserversAdded(t);
    }

    public synchronized void removeTaskByDescription(String description) throws TaskNotFoundException {
        Task found = getTaskByDescriptionInternal(description);
        if (found == null) throw new TaskNotFoundException("Task not found");
        tasks.remove(found);
        LOGGER.info("Task removed: " + description);
        notifyObserversRemoved(found);
    }

    public synchronized Task getTaskByDescription(String description) throws TaskNotFoundException {
        Task t = getTaskByDescriptionInternal(description);
        if (t == null) throw new TaskNotFoundException("Task not found");
        return t;
    }

    private Task getTaskByDescriptionInternal(String description) {
        if (description == null) return null;
        for (Task t : tasks) {
            if (t.getDescription().equalsIgnoreCase(description.trim())) return t;
        }
        return null;
    }

    public synchronized List<Task> getAllTasks() {
        return Collections.unmodifiableList(new ArrayList<>(tasks));
    }

    public synchronized List<Task> getTasksByPriority(PriorityLevel priority) {
        List<Task> res = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getPriority() == priority) res.add(t);
        }
        return res;
    }

    public synchronized void updateTask(String existingDescription, Task updated) throws TaskNotFoundException, TaskConflictException {
        Task existing = getTaskByDescriptionInternal(existingDescription);
        if (existing == null) throw new TaskNotFoundException("Task not found");
        // temporarily remove existing to allow updating time to overlapping with itself
        tasks.remove(existing);
        try {
            Task conflict = findConflict(updated.getStart(), updated.getEnd());
            if (conflict != null) {
                notifyObserversConflict(updated, conflict);
                throw new TaskConflictException("Task conflicts with existing task", conflict.getDescription());
            }
            // replace
            tasks.add(updated);
            LOGGER.info("Task updated: " + existingDescription + " -> " + updated.getDescription());
            notifyObserversUpdated(existing, updated);
        } finally {
            // nothing
        }
    }

    public synchronized void markTaskCompleted(String description) throws TaskNotFoundException {
        Task t = getTaskByDescriptionInternal(description);
        if (t == null) throw new TaskNotFoundException("Task not found");
        t.setCompleted(true);
        LOGGER.info("Task marked completed: " + description);
        notifyObserversUpdated(t, t);
    }

    private Task findConflict(LocalTime start, LocalTime end) {
        // tasks that could overlap: any task with start < end and end > start
        for (Task t : tasks) {
            if (t.getStart().isBefore(end) && t.getEnd().isAfter(start)) {
                return t;
            }
        }
        return null;
    }

    // Observer management
    public void registerObserver(TaskObserver o) {
        if (o == null) return;
        observers.add(o);
    }

    public void unregisterObserver(TaskObserver o) {
        observers.remove(o);
    }

    private void notifyObserversConflict(Task newTask, Task conflicting) {
        for (TaskObserver o : observers) {
            try { o.onConflict(newTask, conflicting); } catch (Exception ex) { LOGGER.warning("Observer failed: " + ex.getMessage()); }
        }
    }

    private void notifyObserversAdded(Task t) {
        for (TaskObserver o : observers) {
            try { o.onAdded(t); } catch (Exception ex) { LOGGER.warning("Observer failed: " + ex.getMessage()); }
        }
    }

    private void notifyObserversRemoved(Task t) {
        for (TaskObserver o : observers) {
            try { o.onRemoved(t); } catch (Exception ex) { LOGGER.warning("Observer failed: " + ex.getMessage()); }
        }
    }

    private void notifyObserversUpdated(Task oldTask, Task newTask) {
        for (TaskObserver o : observers) {
            try { o.onUpdated(oldTask, newTask); } catch (Exception ex) { LOGGER.warning("Observer failed: " + ex.getMessage()); }
        }
    }
}
