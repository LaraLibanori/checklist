package com.checklist.domain.model;

import java.util.UUID;

public class Task {

    private UUID id;
    private String description;
    private TaskStatus status;

    // Usado quando cria uma nova task
    public Task(String description) {
        this.id = UUID.randomUUID();
        this.description = description;
        this.status = TaskStatus.PENDING;
    }

    // Usado quando vem do banco
    public Task(UUID id, String description, TaskStatus status) {
        this.id = id;
        this.description = description;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public boolean isCompleted() {
        return this.status == TaskStatus.COMPLETED;
    }

    public void complete() {
        this.status = TaskStatus.COMPLETED;
    }
}
