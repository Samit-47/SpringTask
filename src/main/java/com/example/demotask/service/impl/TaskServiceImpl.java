package com.example.demotask.service.impl;

import com.example.demotask.dto.request.TaskRequest;
import com.example.demotask.dto.response.TaskResponse;
import com.example.demotask.enums.TaskStatus;
import com.example.demotask.model.Task;
import com.example.demotask.repository.TaskRepository;
import com.example.demotask.service.TaskService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {

        this.taskRepository = taskRepository;
    }

    @Override
    public TaskResponse createTask(TaskRequest taskRequest) {
        // map request dto to DB entity
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setStatus(TaskStatus.valueOf(taskRequest.getStatus()));
        task.setDueDate(taskRequest.getDueDate());
        //Inserting the entity in the db by repository
        Task savedTask = taskRepository.save(task);
        //map the save entity back to response dto
        return mapToResponse(savedTask);
    }

    @Override
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task with id " + id + " not found"));
        return mapToResponse(task);
    }


    public TaskResponse updateTask(Long id, TaskRequest taskRequest){
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: "+ id));
        existingTask.setTitle(taskRequest.getTitle());
        existingTask.setDescription(taskRequest.getDescription());
        existingTask.setStatus(TaskStatus.valueOf(taskRequest.getStatus()));
        existingTask.setDueDate(taskRequest.getDueDate());

        Task updatedTask = taskRepository.save(existingTask);
        return mapToResponse(updatedTask);
    }

    @Override
    public void  deleteTask(Long id){
        if(!taskRepository.existsById(id)){
            throw new RuntimeException("Task not found with id: "+ id);
        }
        taskRepository.deleteById(id);
    }

    //helpers
    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder().id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus().name())
                .createdAt(task.getCreatedAt())
                .dueDate(task.getDueDate())
                .build();
    }
}
