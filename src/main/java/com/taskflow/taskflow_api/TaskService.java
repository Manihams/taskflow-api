package com.taskflow.taskflow_api;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAllTasks() { return repo.findAll(); }

    public Task createTask(Task task) { return repo.save(task); }

    public Task updateTask(Long id, Task updated) {
        Task task = repo.findById(id).orElseThrow();
        task.setTitle(updated.getTitle());
        task.setDescription(updated.getDescription());
        task.setCompleted(updated.isCompleted());
        return repo.save(task);
    }

    public void deleteTask(Long id) { repo.deleteById(id); }
}