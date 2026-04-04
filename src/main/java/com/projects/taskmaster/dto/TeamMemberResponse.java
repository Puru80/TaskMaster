package com.projects.taskmaster.dto;

import com.projects.taskmaster.entity.TeamRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamMemberResponse {
    private UserResponse user;
    private TeamRole role;
    private LocalDateTime joinedAt;
}
