package com.astronaut.scheduler.observer;

import com.astronaut.scheduler.model.Task;
import com.astronaut.scheduler.util.LogUtil;

import java.util.logging.Logger;

public class ConflictObserver implements TaskObserver {
    private static final Logger LOGGER = LogUtil.getLogger(ConflictObserver.class.getName());

    @Override
    public void onConflict(Task newTask, Task existingTask) {
        String msg = String.format("Conflict: new task '%s' (%s-%s) overlaps existing '%s' (%s-%s)",
                newTask.getDescription(), newTask.getStart(), newTask.getEnd(),
                existingTask.getDescription(), existingTask.getStart(), existingTask.getEnd());
        LOGGER.warning(msg);
        System.out.println("[Observer] " + msg);
    }

    @Override
    public void onAdded(Task t) {
        LOGGER.info("Observer: task added: " + t.getDescription());
    }

    @Override
    public void onRemoved(Task t) {
        LOGGER.info("Observer: task removed: " + t.getDescription());
    }

    @Override
    public void onUpdated(Task oldTask, Task newTask) {
        LOGGER.info("Observer: task updated: " + oldTask.getDescription() + " -> " + newTask.getDescription());
    }
}
