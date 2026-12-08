package org.my.expensetrackerapi.dto;

public record ErrorResponse(
        String error,
        String message
) {}