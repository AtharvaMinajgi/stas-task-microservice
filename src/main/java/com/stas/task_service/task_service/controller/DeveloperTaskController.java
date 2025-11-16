package com.stas.task_service.task_service.controller;

import com.stas.task_service.task_service.dto.TaskResponseDto;
import com.stas.task_service.task_service.service.DeveloperTaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/developer")
public class DeveloperTaskController {

    @Autowired
    private DeveloperTaskService developerTaskService;

    @GetMapping("/{developerId}/dashboardStats")
    public ResponseEntity<Map<String, Integer>> getDashboardStats(@PathVariable Long developerId) {
        return ResponseEntity.ok(developerTaskService.getDashboardStats(developerId));
    }

    @GetMapping("/{developerId}/myTasks")
    public ResponseEntity<List<TaskResponseDto>> getOldestFiveTasks(@PathVariable Long developerId) {
        return ResponseEntity.ok(developerTaskService.getOldestFiveTasks(developerId));
    }

    @GetMapping("/{developerId}/myAllTasks")
    public ResponseEntity<List<TaskResponseDto>> getAllMyTasks(@PathVariable Long developerId) {
        return ResponseEntity.ok(developerTaskService.getAllMyTasks(developerId));
    }

    @PutMapping("/{developerId}/task/{taskId}/updateTask")
    public ResponseEntity<TaskResponseDto> updateStatus(
            @PathVariable Long developerId,
            @PathVariable Long taskId,
            @RequestBody Map<String, String> request
    ) {
        return ResponseEntity.ok(
                developerTaskService.updateStatus(taskId, request.get("status"))
        );
    }

    @GetMapping("/{developerId}/feedbacks")
    public ResponseEntity<List<Map<String, Object>>> getFeedbacks(@PathVariable Long developerId) {
        return ResponseEntity.ok(developerTaskService.getFeedbacks(developerId));
    }

    @GetMapping("/{developerId}/skills")
    public ResponseEntity<List<String>> getSkills(@PathVariable Long developerId) {
        return ResponseEntity.ok(developerTaskService.getSkills(developerId));
    }

    @PostMapping("/{developerId}/addSkills")
    public ResponseEntity<Map<String, String>> addSkill(
            @PathVariable Long developerId,
            @RequestBody Map<String, String> request) {
        developerTaskService.addSkill(developerId, request.get("skill"));
        return ResponseEntity.ok(Map.of("message", "Skill added successfully"));
    }

    @DeleteMapping("/{developerId}/removeSkill")
    public ResponseEntity<Map<String, String>> removeSkill(
            @PathVariable Long developerId,
            @RequestBody Map<String, String> request) {
        developerTaskService.removeSkill(developerId, request.get("skill"));
        return ResponseEntity.ok(Map.of("message", "Skill removed"));
    }

    @GetMapping("/allSkills")
    public ResponseEntity<List<String>> getAllSkills() {
        return ResponseEntity.ok(developerTaskService.getAllSkills());
    }
}