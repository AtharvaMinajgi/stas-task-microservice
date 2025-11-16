package com.stas.task_service.task_service.serviceImpl;

import com.stas.task_service.task_service.dto.TaskResponseDto;
import com.stas.task_service.task_service.entity.Task;
import com.stas.task_service.task_service.mapper.TaskMapper;
import com.stas.task_service.task_service.repository.TaskRepository;
import com.stas.task_service.task_service.service.DeveloperTaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DeveloperTaskServiceImpl implements DeveloperTaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public List<TaskResponseDto> getOldestFiveTasks(Long userId) {
        return taskRepository.findByAssignedUserId(userId)
                .stream()
                .sorted(Comparator.comparing(Task::getDueDate,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .limit(5)
                .map(TaskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDto> getAllMyTasks(Long userId) {
        return taskRepository.findByAssignedUserId(userId)
                .stream()
                .map(TaskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponseDto> getMyTasks(Long userId) {
        return getOldestFiveTasks(userId);
    }

    @Override
    public TaskResponseDto updateStatus(Long taskId, String status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(status);

        if ("COMPLETED".equalsIgnoreCase(status)) {
            task.setCompletedDate(LocalDate.now());
        }

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public Map<String, Integer> getDashboardStats(Long userId) {
        List<Task> tasks = taskRepository.findByAssignedUserId(userId);

        int total = tasks.size();
        int pending = (int) tasks.stream().filter(t -> "PENDING".equalsIgnoreCase(t.getStatus())).count();
        int completed = (int) tasks.stream().filter(t -> "COMPLETED".equalsIgnoreCase(t.getStatus())).count();

        int overdue = (int) tasks.stream().filter(t -> {
            if (t.getDueDate() == null) return false;
            return t.getDueDate().isBefore(LocalDate.now()) &&
                    !t.getStatus().equalsIgnoreCase("COMPLETED");
        }).count();

        Map<String, Integer> stats = new HashMap<>();
        stats.put("myTasks", total);
        stats.put("pending", pending);
        stats.put("completed", completed);
        stats.put("overdue", overdue);

        return stats;
    }

    @Override
    public List<Map<String, Object>> getFeedbacks(Long userId) {
        return List.of();
    }

    private final Map<Long, List<String>> userSkills = new HashMap<>();

    @Override
    public List<String> getSkills(Long userId) {
        return userSkills.getOrDefault(userId, new ArrayList<>());
    }

    @Override
    public void addSkill(Long userId, String skill) {
        userSkills.putIfAbsent(userId, new ArrayList<>());
        userSkills.get(userId).add(skill);
    }

    @Override
    public void removeSkill(Long userId, String skill) {
        if (userSkills.containsKey(userId)) {
            userSkills.get(userId).remove(skill);
        }
    }

    @Override
    public List<String> getAllSkills() {
        return List.of("Java", "Spring", "React", "SQL", "Docker", "AWS", "C++", "Node.js");
    }

    @Override
    public TaskResponseDto getTaskById(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return TaskMapper.toDto(task);
    }
}