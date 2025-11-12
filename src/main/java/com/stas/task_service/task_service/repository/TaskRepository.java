package com.stas.task_service.task_service.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stas.task_service.task_service.entity.Task;


@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Fetch all tasks for a specific project
    List<Task> findByProjectId(Long projectId);

    // Fetch all tasks assigned to a specific user
    List<Task> findByAssignedUserId(Long userId);
}
