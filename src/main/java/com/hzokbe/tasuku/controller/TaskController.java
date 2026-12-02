package com.hzokbe.tasuku.controller;

import com.hzokbe.tasuku.request.CreateTaskRequest;
import com.hzokbe.tasuku.request.UpdateTaskRequest;
import com.hzokbe.tasuku.response.TaskResponse;
import com.hzokbe.tasuku.service.TaskService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;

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

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public List<TaskResponse> getAll() {
    return service.getAll();
  }

  @GET
  @Path("/{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public TaskResponse getById(@PathParam("id") UUID id) {
    return service.getById(id);
  }

  @PUT
  @Path("/{id}")
  @Produces(MediaType.APPLICATION_JSON)
  public TaskResponse update(@PathParam("id") UUID id, UpdateTaskRequest request) {
    return service.update(id, request);
  }

  @DELETE
  @Path("/{id}")
  public Response delete(@PathParam("id") UUID id) {
    service.delete(id);

    return Response.status(Response.Status.NO_CONTENT).build();
  }
}
