package org.example.service;

import org.example.dto.DishRequest;
import org.example.dto.DishResponse;
import org.example.exception.ResourceNotFoundException;
import org.example.model.Dish;
import org.example.repository.DishRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    private final DishRepository dishRepository;

    // ВОТ ОН - ручной конструктор вместо @RequiredArgsConstructor
    public DishServiceImpl(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @Override
    public List<DishResponse> findAll() {
        return dishRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public DishResponse findById(Long id) {
        return toResponse(getDishOrThrow(id));
    }

    @Override
    @Transactional
    public DishResponse create(DishRequest request) {
        Dish dish = new Dish(request.name(), request.category(), request.price(), request.weightGrams());
        return toResponse(dishRepository.save(dish));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        dishRepository.delete(getDishOrThrow(id));
    }

    private Dish getDishOrThrow(Long id) {
        return dishRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dish with id " + id + " not found"));
    }

    private DishResponse toResponse(Dish dish) {
        return new DishResponse(
                dish.getId(),
                dish.getName(),
                dish.getCategory(),
                dish.getPrice(),
                dish.getWeightGrams(),
                dish.isAvailable()
        );
    }
}