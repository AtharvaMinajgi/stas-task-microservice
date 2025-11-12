package com.stas.task_service.task_service.mapper;


import java.util.List;
import java.util.stream.Collectors;

import com.stas.task_service.task_service.dto.TaskResponseDto;
import com.stas.task_service.task_service.entity.Task;


public class TaskMapper {

    public static TaskResponseDto toDto(Task task) {
        if (task == null) return null;

        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getName());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        dto.setStartDate(task.getStartDate());
        dto.setDueDate(task.getDueDate());
        dto.setCompletedDate(task.getCompletedDate());
        dto.setProjectId(task.getProjectId());
        dto.setAssignedUserId(task.getAssignedUserId());
        dto.setCreatedByUserId(task.getCreatedByUserId());

        return dto;
    }

    public static List<TaskResponseDto> toDtoList(List<Task> tasks) {
        return tasks.stream()
                .map(TaskMapper::toDto)
                .collect(Collectors.toList());
    }
}
