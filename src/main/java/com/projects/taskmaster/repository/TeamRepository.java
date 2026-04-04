package com.projects.taskmaster.repository;

import com.projects.taskmaster.entity.Team;
import com.projects.taskmaster.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByCreatedBy(User user);
}
