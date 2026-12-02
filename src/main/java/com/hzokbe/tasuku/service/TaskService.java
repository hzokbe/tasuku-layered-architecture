package com.hzokbe.tasuku.service;

import com.hzokbe.tasuku.exception.TaskNotFoundException;
import com.hzokbe.tasuku.model.Task;
import com.hzokbe.tasuku.request.CreateTaskRequest;
import com.hzokbe.tasuku.request.UpdateTaskRequest;
import com.hzokbe.tasuku.response.TaskResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class TaskService {
  @Transactional
  public TaskResponse create(CreateTaskRequest request) {
    var task = new Task(request.title(), request.description());

    task.persist();

    return new TaskResponse(task.id, task.title, task.description);
  }

  public List<TaskResponse> getAll() {
    List<Task> tasks = Task.listAll();

    return tasks.stream().map(t -> new TaskResponse(t.id, t.title, t.description)).toList();
  }

  public TaskResponse getById(UUID id) {
    Task task = Task.findById(id);

    if (task == null) {
      throw new TaskNotFoundException();
    }

    return new TaskResponse(task.id, task.title, task.description);
  }

  @Transactional
  public TaskResponse update(UUID id, UpdateTaskRequest request) {
    Task task = Task.findById(id);

    if (task == null) {
      throw new TaskNotFoundException();
    }

    task.title = request.title();

    task.description = request.description();

    task.persist();

    return new TaskResponse(task.id, task.title, task.description);
  }

  @Transactional
  public void delete(UUID id) {
    Task task = Task.findById(id);

    if (task == null) {
      throw new TaskNotFoundException();
    }

    task.delete();
  }
}
