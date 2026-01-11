package com.checklist.application.service;

import com.checklist.domain.model.Task;
import com.checklist.domain.port.in.ListTasksUseCase;
import com.checklist.domain.port.out.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTasksService implements ListTasksUseCase {

    private final TaskRepository taskRepository;

    public ListTasksService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<Task> list() {
        return taskRepository.findAll();
    }
}
