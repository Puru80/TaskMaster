package com.projects.taskmaster.service;

import com.projects.taskmaster.dto.*;
import com.projects.taskmaster.entity.*;
import com.projects.taskmaster.repository.TeamMemberRepository;
import com.projects.taskmaster.repository.TeamRepository;
import com.projects.taskmaster.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final UserRepository userRepository;

    @Transactional
    public TeamResponse createTeam(CreateTeamRequest request, String userEmail) {
        User creator = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Team team = Team.builder()
                .name(request.getName())
                .description(request.getDescription())
                .createdBy(creator)
                .build();

        Team saved = teamRepository.save(team);

        TeamMember member = TeamMember.builder()
                .id(TeamMember.TeamMemberId.builder()
                        .teamId(saved.getId())
                        .userId(creator.getId())
                        .build())
                .team(saved)
                .user(creator)
                .role(TeamRole.OWNER)
                .build();

        teamMemberRepository.save(member);

        return mapToResponse(saved);
    }

    public List<TeamResponse> getUserTeams(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<TeamMember> memberships = teamMemberRepository.findByTeamId(null);
        
        List<Team> teams = teamMemberRepository.findAll().stream()
                .filter(m -> m.getUser().getId().equals(user.getId()))
                .map(TeamMember::getTeam)
                .distinct()
                .collect(Collectors.toList());

        return teams.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public TeamResponse getTeamById(Long id) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));
        return mapToResponse(team);
    }

    @Transactional
    public TeamMemberResponse addMember(Long teamId, AddMemberRequest request, String userEmail) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        User memberUser = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (teamMemberRepository.existsByTeamIdAndUserId(teamId, request.getUserId())) {
            throw new RuntimeException("User is already a member of this team");
        }

        TeamMember member = TeamMember.builder()
                .id(TeamMember.TeamMemberId.builder()
                        .teamId(teamId)
                        .userId(request.getUserId())
                        .build())
                .team(team)
                .user(memberUser)
                .role(request.getRole() != null ? request.getRole() : TeamRole.MEMBER)
                .build();

        teamMemberRepository.save(member);

        return mapMemberToResponse(member);
    }

    @Transactional
    public void removeMember(Long teamId, Long userId) {
        var id = TeamMember.TeamMemberId.builder()
                .teamId(teamId)
                .userId(userId)
                .build();
        
        teamMemberRepository.deleteById(id);
    }

    public List<TeamMemberResponse> getTeamMembers(Long teamId) {
        List<TeamMember> members = teamMemberRepository.findByTeamId(teamId);
        return members.stream()
                .map(this::mapMemberToResponse)
                .collect(Collectors.toList());
    }

    private TeamResponse mapToResponse(Team team) {
        return TeamResponse.builder()
                .id(team.getId())
                .name(team.getName())
                .description(team.getDescription())
                .createdBy(mapUserToResponse(team.getCreatedBy()))
                .createdAt(team.getCreatedAt())
                .build();
    }

    private TeamMemberResponse mapMemberToResponse(TeamMember member) {
        return TeamMemberResponse.builder()
                .user(mapUserToResponse(member.getUser()))
                .role(member.getRole())
                .joinedAt(member.getJoinedAt())
                .build();
    }

    private UserResponse mapUserToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
