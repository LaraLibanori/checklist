package com.checklist.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SpringTaskRepository extends JpaRepository<TaskEntity, UUID> {
}
