package org.example.service;

import org.example.dto.DishRequest;
import org.example.dto.DishResponse;
import java.util.List;

public interface DishService {
    List<DishResponse> findAll();
    DishResponse findById(Long id);
    DishResponse create(DishRequest request);
    void delete(Long id);
}