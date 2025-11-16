package com.stas.task_service.task_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import com.stas.task_service.task_service.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // ---------------- MANAGER ----------------

    // Fetch all tasks for a specific project
    List<Task> findByProjectId(Long projectId);


    // ---------------- DEVELOPER ----------------

    // Fetch all tasks assigned to a specific developer
    List<Task> findByAssignedUserId(Long userId);

    // Oldest tasks for dashboard (sorted by due date)
    @Query("SELECT t FROM Task t WHERE t.assignedUserId = :userId ORDER BY t.dueDate ASC")
    List<Task> findOldestTasks(@Param("userId") Long userId);


    // -------- Dashboard Stats --------

    @Query("SELECT COUNT(t) FROM Task t WHERE t.assignedUserId = :userId")
    int countTasks(@Param("userId") Long userId);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.assignedUserId = :userId AND t.status = 'COMPLETED'")
    int countCompleted(@Param("userId") Long userId);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.assignedUserId = :userId AND t.status = 'PENDING'")
    int countPending(@Param("userId") Long userId);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.assignedUserId = :userId AND t.status = 'OVERDUE'")
    int countOverdue(@Param("userId") Long userId);
}