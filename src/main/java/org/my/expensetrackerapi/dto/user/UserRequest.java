package org.my.expensetrackerapi.dto.user;

import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "User name must not be blank")
        String name
) {}