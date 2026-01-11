package com.checklist.adapters.in.controller;

import com.checklist.domain.model.Task;
import com.checklist.domain.port.in.CreateTaskUseCase;
import com.checklist.domain.port.in.ListTasksUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final ListTasksUseCase listTasksUseCase;

    public TaskController(CreateTaskUseCase createTaskUseCase,
                          ListTasksUseCase listTasksUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.listTasksUseCase = listTasksUseCase;
    }

    @PostMapping
    public void create(@RequestBody TaskRequest request) {
        createTaskUseCase.create(request.description());
    }

    @GetMapping
    public List<Task> list() {
        return listTasksUseCase.list();
    }
}
