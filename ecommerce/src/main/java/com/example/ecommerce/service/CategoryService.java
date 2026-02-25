package com.example.ecommerce.service;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.entity.category;
import com.example.ecommerce.repository.CategoryRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class CategoryService {


    private final CategoryRepo categoryRepo;

    public CategoryService(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;

    }

    public category createCategory(category c) {
        return categoryRepo.save(c);
    }

    public List<CategoryDTO> getAllCategory() {
        return categoryRepo.findAll()
                .stream()
                .map(c -> new CategoryDTO(c.getId(),c.getName())).collect(Collectors.toList());
    }
}
