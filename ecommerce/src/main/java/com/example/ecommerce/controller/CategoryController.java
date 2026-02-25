package com.example.ecommerce.controller;


import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.entity.category;
import com.example.ecommerce.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    //create category
    @PostMapping
    public category createCategory(@RequestBody category category) {
        return categoryService.createCategory(category);
    }


    //get  all category
    @GetMapping
    public List<CategoryDTO> getCategory() {

        return categoryService.getAllCategory();
    }

}
