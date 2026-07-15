package com.example.demotask.service;

import com.example.demotask.dto.request.TaskRequest;
import com.example.demotask.dto.response.TaskResponse;
import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskRequest taskRequest);

    List<TaskResponse> getAllTasks();

    TaskResponse getTaskById(Long id);

    TaskResponse updateTask(Long id, TaskRequest taskRequest);

    void deleteTask(Long id);
}