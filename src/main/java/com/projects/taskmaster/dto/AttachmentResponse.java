package com.projects.taskmaster.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentResponse {
    private Long id;
    private Long taskId;
    private UserResponse user;
    private String fileName;
    private String filePath;
    private LocalDateTime uploadedAt;
}
