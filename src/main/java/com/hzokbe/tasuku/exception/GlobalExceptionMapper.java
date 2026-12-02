package com.hzokbe.tasuku.exception;

import com.hzokbe.tasuku.response.ErrorResponse;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

public class GlobalExceptionMapper {
  @ServerExceptionMapper
  public Response handleTaskNotFound(TaskNotFoundException exception) {
    return Response.status(Response.Status.BAD_REQUEST)
        .entity(new ErrorResponse(exception.getMessage()))
        .build();
  }
}
