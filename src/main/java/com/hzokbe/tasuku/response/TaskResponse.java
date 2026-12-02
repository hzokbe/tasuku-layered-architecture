package com.hzokbe.tasuku.response;

import java.util.UUID;

public record TaskResponse(UUID id, String title, String description) {}
