package com.projects.taskmaster.dto;

import com.projects.taskmaster.entity.TaskPriority;
import com.projects.taskmaster.entity.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private TaskStatus status;
    private TaskPriority priority;
    private UserResponse assignee;
    private UserResponse createdBy;
    private Long teamId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
