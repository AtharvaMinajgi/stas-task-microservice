package com.stas.task_service.task_service.dto;

public class TaskAssignmentDto {
    private Long taskId;
    private Long assignedUserId;

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }

    public Long getAssignedUserId() { return assignedUserId; }
    public void setAssignedUserId(Long assignedUserId) { this.assignedUserId = assignedUserId; }
}
