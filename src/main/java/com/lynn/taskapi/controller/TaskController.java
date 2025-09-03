package com.lynn.taskapi.controller;

import com.lynn.taskapi.dto.TaskRequest;
import com.lynn.taskapi.dto.TaskResponse;
import com.lynn.taskapi.entity.TaskStatus;
import com.lynn.taskapi.entity.User;
import com.lynn.taskapi.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<Page<TaskResponse>> list(
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) TaskStatus status
    ) {
        return ResponseEntity.ok(taskService.list(user, page, size, status));
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@AuthenticationPrincipal User user,
                                               @Valid @RequestBody TaskRequest request) {
        return ResponseEntity.status(201).body(taskService.create(user, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> get(@AuthenticationPrincipal User user, @PathVariable Long id) {
        return ResponseEntity.ok(taskService.get(user, id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> update(@AuthenticationPrincipal User user,
                                               @PathVariable Long id,
                                               @RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.update(user, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@AuthenticationPrincipal User user, @PathVariable Long id) {
        taskService.delete(user, id);
        return ResponseEntity.noContent().build();
    }
}