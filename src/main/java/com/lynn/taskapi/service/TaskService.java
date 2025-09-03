package com.lynn.taskapi.service;

import com.lynn.taskapi.dto.TaskRequest;
import com.lynn.taskapi.dto.TaskResponse;
import com.lynn.taskapi.entity.Task;
import com.lynn.taskapi.entity.TaskStatus;
import com.lynn.taskapi.entity.User;
import com.lynn.taskapi.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponse create(User user, TaskRequest request) {
        Task task = Task.builder()
                .user(user)
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : TaskStatus.PENDING)
                .build();
        Task saved = taskRepository.save(task);
        return map(saved);
    }

    public Page<TaskResponse> list(User user, Integer page, Integer size, TaskStatus status) {
        Pageable pageable = PageRequest.of(page != null ? page : 0, size != null ? size : 10);
        Page<Task> data = (status == null)
                ? taskRepository.findByUser(user, pageable)
                : taskRepository.findByUserAndStatus(user, status, pageable);
        return data.map(this::map);
    }

    public TaskResponse get(User user, Long id) {
        Task t = taskRepository.findById(id)
                .filter(task -> task.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        return map(t);
    }

    public TaskResponse update(User user, Long id, TaskRequest request) {
        Task t = taskRepository.findById(id)
                .filter(task -> task.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        if (request.getTitle() != null) t.setTitle(request.getTitle());
        if (request.getDescription() != null) t.setDescription(request.getDescription());
        if (request.getStatus() != null) t.setStatus(request.getStatus());

        return map(taskRepository.save(t));
    }

    public void delete(User user, Long id) {
        Task t = taskRepository.findById(id)
                .filter(task -> task.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        taskRepository.delete(t);
    }

    private TaskResponse map(Task t) {
        return TaskResponse.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .status(t.getStatus())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }
}