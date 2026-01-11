package com.checklist.domain.port.in;

import com.checklist.domain.model.Task;
import java.util.List;

public interface GetTasksUseCase {
    List<Task> getAll();
}
