package org.my.expensetrackerapi.dto.category;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequest(
        @NotBlank(message = "Category name must not be blank")
        String name
) {}