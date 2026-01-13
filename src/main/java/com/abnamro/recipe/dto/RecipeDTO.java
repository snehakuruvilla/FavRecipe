package com.abnamro.recipe.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record RecipeDTO(
        Long id,

        @NotBlank(message = "Name cannot be empty")
        String name,

        @NotNull(message = "Vegetarian status is required")
        Boolean vegetarian,

        @Min(value = 1, message = "Servings must be at least 1")
        Integer servings,

        @NotEmpty(message = "At least one ingredient is required")
        Set<String> ingredients,

        @NotBlank(message = "Instructions cannot be empty")
        String instructions
) {}