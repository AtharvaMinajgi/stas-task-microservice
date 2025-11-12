package com.stas.task_service.task_service.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.stas.task_service.task_service.dto.TaskAssignmentDto;
import com.stas.task_service.task_service.dto.TaskCreateDto;
import com.stas.task_service.task_service.dto.TaskResponseDto;
import com.stas.task_service.task_service.dto.TaskUpdateDto;
import com.stas.task_service.task_service.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // ✅ Create new task (Manager)
    @PostMapping("/create")
    public ResponseEntity<TaskResponseDto> createTask(@RequestBody TaskCreateDto dto) {
        return ResponseEntity.ok(taskService.createTask(dto));
    }

    // ✅ Update task details (Manager/Developer)
    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponseDto> updateTask(
            @PathVariable Long taskId,
            @RequestBody TaskUpdateDto dto) {
        return ResponseEntity.ok(taskService.updateTask(taskId, dto));
    }

    // ✅ Assign task to a developer (Manager)
    @PostMapping("/assign")
    public ResponseEntity<TaskResponseDto> assignTask(@RequestBody TaskAssignmentDto dto) {
        return ResponseEntity.ok(taskService.assignTask(dto));
    }

    // ✅ Update task status (Developer)
    @PutMapping("/{taskId}/status")
    public ResponseEntity<TaskResponseDto> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestBody Map<String, String> request) {
        String status = request.get("status");
        return ResponseEntity.ok(taskService.updateTaskStatus(taskId, status));
    }

    // ✅ Get all tasks under a specific project (Manager)
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TaskResponseDto>> getTasksByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(taskService.getTasksByProjectId(projectId));
    }

    // ✅ Get all tasks assigned to a specific user (Developer)
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponseDto>> getTasksByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(taskService.getTasksByAssignedUser(userId));
    }

    // ✅ Get task by ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    // ✅ Delete task (Manager/Admin)
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Map<String, String>> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.ok(Map.of("message", "Task deleted successfully"));
    }
}
