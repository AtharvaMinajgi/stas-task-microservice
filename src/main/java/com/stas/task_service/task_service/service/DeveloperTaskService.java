package com.stas.task_service.task_service.service;

import com.stas.task_service.task_service.dto.TaskResponseDto;

import java.util.List;
import java.util.Map;

public interface DeveloperTaskService {

    // Fetch 5 oldest tasks
    List<TaskResponseDto> getOldestFiveTasks(Long userId);

    // Fetch all tasks assigned to me
    List<TaskResponseDto> getAllMyTasks(Long userId);

    // Fetch only active or top tasks
    List<TaskResponseDto> getMyTasks(Long userId);

    // Update only the status
    TaskResponseDto updateStatus(Long taskId, String status);

    // Dashboard counts
    Map<String, Integer> getDashboardStats(Long userId);

    // Feedback list
    List<Map<String, Object>> getFeedbacks(Long userId);

    // Skills
    List<String> getSkills(Long userId);
    void addSkill(Long userId, String skill);
    void removeSkill(Long userId, String skill);

    // For autocomplete list
    List<String> getAllSkills();

    // Fetch a single task
    TaskResponseDto getTaskById(Long taskId);
}