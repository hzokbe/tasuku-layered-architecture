package com.hzokbe.tasuku.service;

import com.hzokbe.tasuku.model.Task;
import com.hzokbe.tasuku.request.CreateTaskRequest;
import com.hzokbe.tasuku.response.TaskResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TaskService {
  @Transactional
  public TaskResponse create(CreateTaskRequest request) {
    var task = new Task(request.title(), request.description());

    task.persist();

    return new TaskResponse(task.id, task.title, task.description);
  }
}
