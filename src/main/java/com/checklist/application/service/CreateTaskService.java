package com.checklist.application.service;

import com.checklist.domain.model.Task;
import com.checklist.domain.port.in.CreateTaskUseCase;
import com.checklist.domain.port.out.TaskRepository;
import org.springframework.stereotype.Service;


@Service
public class CreateTaskService implements CreateTaskUseCase {

    private final TaskRepository repository;

    public CreateTaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public void create(String description) {
        Task task = new Task(description);
        repository.save(task);
    }
}
