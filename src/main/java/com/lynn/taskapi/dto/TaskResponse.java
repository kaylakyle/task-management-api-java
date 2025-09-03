package com.lynn.taskapi.dto;

import com.lynn.taskapi.entity.TaskStatus;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data @Builder
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}