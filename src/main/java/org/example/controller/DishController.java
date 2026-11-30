package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.DishRequest;
import org.example.dto.DishResponse;
import org.example.service.DishService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    private final DishService dishService;

    // Ручной конструктор вместо @RequiredArgsConstructor
    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public List<DishResponse> getAll() {
        return dishService.findAll();
    }

    @GetMapping("/{id}")
    public DishResponse getById(@PathVariable Long id) {
        return dishService.findById(id);
    }

    @PostMapping
    public ResponseEntity<DishResponse> create(@Valid @RequestBody DishRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dishService.create(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dishService.delete(id);
        return ResponseEntity.noContent().build();
    }
}