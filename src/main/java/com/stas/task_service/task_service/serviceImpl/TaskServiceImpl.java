package com.stas.task_service.task_service.serviceImpl;


import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stas.task_service.task_service.dto.TaskAssignmentDto;
import com.stas.task_service.task_service.dto.TaskCreateDto;
import com.stas.task_service.task_service.dto.TaskResponseDto;
import com.stas.task_service.task_service.dto.TaskUpdateDto;
import com.stas.task_service.task_service.entity.Task;
import com.stas.task_service.task_service.mapper.TaskMapper;
import com.stas.task_service.task_service.repository.TaskRepository;
import com.stas.task_service.task_service.service.TaskService;


@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public TaskResponseDto createTask(TaskCreateDto dto) {
        Task task = new Task();
        task.setName(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority() != null ? dto.getPriority() : "MEDIUM");
        task.setStartDate(dto.getStartDate() != null ? dto.getStartDate() : LocalDate.now());
        task.setDueDate(dto.getDueDate());
        task.setStatus("PENDING");
        task.setProjectId(dto.getProjectId());
        task.setAssignedUserId(dto.getAssignedUserId());
        task.setCreatedByUserId(dto.getCreatedByUserId());

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public TaskResponseDto updateTask(Long taskId, TaskUpdateDto dto) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + taskId));

        if (dto.getTitle() != null) task.setName(dto.getTitle());
        if (dto.getDescription() != null) task.setDescription(dto.getDescription());
        if (dto.getPriority() != null) task.setPriority(dto.getPriority());
        if (dto.getStatus() != null) task.setStatus(dto.getStatus());
        if (dto.getDueDate() != null) task.setDueDate(dto.getDueDate());
        if (dto.getAssignedUserId() != null) task.setAssignedUserId(dto.getAssignedUserId());

        if ("COMPLETED".equalsIgnoreCase(dto.getStatus()))
            task.setCompletedDate(LocalDate.now());

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public TaskResponseDto assignTask(TaskAssignmentDto dto) {
        Task task = taskRepository.findById(dto.getTaskId())
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + dto.getTaskId()));

        task.setAssignedUserId(dto.getAssignedUserId());
        task.setStatus("ASSIGNED");

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public TaskResponseDto updateTaskStatus(Long taskId, String status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + taskId));

        task.setStatus(status);

        if ("COMPLETED".equalsIgnoreCase(status))
            task.setCompletedDate(LocalDate.now());

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public List<TaskResponseDto> getTasksByProjectId(Long projectId) {
        return taskRepository.findByProjectId(projectId)
                .stream()
                .map(TaskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDto> getTasksByAssignedUser(Long userId) {
        return taskRepository.findByAssignedUserId(userId)
                .stream()
                .map(TaskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));
        return TaskMapper.toDto(task);
    }

    @Override
    public void deleteTask(Long taskId) {
        if (!taskRepository.existsById(taskId))
            throw new RuntimeException("Task not found with ID: " + taskId);
        taskRepository.deleteById(taskId);
    }
}