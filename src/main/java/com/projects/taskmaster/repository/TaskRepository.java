package com.projects.taskmaster.repository;

import com.projects.taskmaster.entity.Task;
import com.projects.taskmaster.entity.TaskPriority;
import com.projects.taskmaster.entity.TaskStatus;
import com.projects.taskmaster.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

    Page<Task> findByCreatedBy(User user, Pageable pageable);

    Page<Task> findByAssignee(User user, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.createdBy = :user OR t.assignee = :user")
    Page<Task> findByUserTasks(@Param("user") User user, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.team.id = :teamId")
    Page<Task> findByTeamId(@Param("teamId") Long teamId, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.createdBy = :user OR t.assignee = :user OR t.team.id = :teamId")
    Page<Task> findUserAndTeamTasks(
            @Param("user") User user,
            @Param("teamId") Long teamId,
            Pageable pageable
    );
}
