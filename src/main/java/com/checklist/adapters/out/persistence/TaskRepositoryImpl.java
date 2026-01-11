package com.checklist.adapters.out.persistence;

import com.checklist.domain.model.Task;
import com.checklist.domain.port.out.TaskRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskRepositoryImpl implements TaskRepository {

    private final SpringTaskRepository springRepo;

    public TaskRepositoryImpl(SpringTaskRepository springRepo) {
        this.springRepo = springRepo;
    }

    @Override
    public void save(Task task) {

        TaskEntity entity = TaskEntity.builder()
                .description(task.getDescription())
                .completed(task.isCompleted())
                .build();

        springRepo.save(entity);
    }

    @Override
    public List<Task> findAll() {
        return springRepo.findAll()
                .stream()
                .map(entity -> new Task(
                        entity.getDescription()
                ))
                .toList();
    }

}
