package com.lynn.taskapi.repository;

import com.lynn.taskapi.entity.Task;
import com.lynn.taskapi.entity.TaskStatus;
import com.lynn.taskapi.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByUser(User user, Pageable pageable);
    Page<Task> findByUserAndStatus(User user, TaskStatus status, Pageable pageable);
}