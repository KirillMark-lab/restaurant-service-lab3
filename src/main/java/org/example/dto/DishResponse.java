package org.example.dto;

import org.example.model.DishCategory;

public record DishResponse(
        Long id,
        String name,
        DishCategory category,
        double price,
        int weightGrams,
        boolean available
) {}