package com.checklist.domain.port.out;

import com.checklist.domain.model.Task;
import java.util.List;

public interface TaskRepository {

    void save(Task task);

    List<Task> findAll();
}
