package com.projects.taskmaster.dto;

import com.projects.taskmaster.entity.TaskPriority;
import com.projects.taskmaster.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTaskRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private LocalDateTime dueDate;

    @NotNull(message = "Priority is required")
    private TaskPriority priority;

    private Long assigneeId;

    private Long teamId;
}
