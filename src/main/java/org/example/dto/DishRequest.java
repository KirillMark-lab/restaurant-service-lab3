package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.model.DishCategory;

public record DishRequest(
        @NotBlank(message = "Name cannot be empty") String name,
        @NotNull(message = "Category cannot be null") DishCategory category,
        @Positive(message = "Price must be positive") double price,
        @Positive(message = "Weight must be positive") int weightGrams
) {}