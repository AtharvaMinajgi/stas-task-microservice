package com.stas.task_service.task_service.service;


import java.util.List;

import com.stas.task_service.task_service.dto.TaskAssignmentDto;
import com.stas.task_service.task_service.dto.TaskCreateDto;
import com.stas.task_service.task_service.dto.TaskResponseDto;
import com.stas.task_service.task_service.dto.TaskUpdateDto;


public interface TaskService {

    // Create a new task (Manager)
    TaskResponseDto createTask(TaskCreateDto dto);

    // Update task details (Manager/Developer)
    TaskResponseDto updateTask(Long taskId, TaskUpdateDto dto);

    // Assign a developer to task (Manager)
    TaskResponseDto assignTask(TaskAssignmentDto dto);

    // Change task status (Developer)
    TaskResponseDto updateTaskStatus(Long taskId, String status);

    // Get all tasks under a project (Manager)
    List<TaskResponseDto> getTasksByProjectId(Long projectId);

    // Get all tasks assigned to a specific user (Developer)
    List<TaskResponseDto> getTasksByAssignedUser(Long userId);

    // Get single task by ID
    TaskResponseDto getTaskById(Long id);

    // Delete task (Manager/Admin)
    void deleteTask(Long taskId);
}
