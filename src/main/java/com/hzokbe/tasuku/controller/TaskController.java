package com.hzokbe.tasuku.controller;

import com.hzokbe.tasuku.request.CreateTaskRequest;
import com.hzokbe.tasuku.service.TaskService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tasks")
public class TaskController {
  private final TaskService service;

  public TaskController(TaskService service) {
    this.service = service;
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response create(CreateTaskRequest request) {
    return Response.status(Response.Status.OK).entity(service.create(request)).build();
  }
}
