package com.astronaut.scheduler.observer;

import com.astronaut.scheduler.model.Task;

public interface TaskObserver {
    void onConflict(Task newTask, Task existingTask);
    void onAdded(Task t);
    void onRemoved(Task t);
    void onUpdated(Task oldTask, Task newTask);
}
