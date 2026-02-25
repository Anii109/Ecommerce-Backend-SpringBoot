package com.example.ecommerce.controller;


import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.product;
import com.example.ecommerce.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {

        this.productService = productService;
    }

    // Create product
    @PostMapping("/{categoryId}")
    public product createProduct(@RequestBody product product, @PathVariable Long caregoryId) {
        return productService.addProduct(product, caregoryId);
    }


    //Get all products
    @GetMapping
    public List<ProductDTO> getAllProducts() {

        return productService.getAllProduct();
    }


    //Get product by Id
    @GetMapping("/{productId}")
    public ProductDTO getProductById(@PathVariable Long productId) {

        return productService.getProductById(productId);
    }


    //Get product by category
    @GetMapping("/category/{categoryId}")
    public List<ProductDTO> getProductsByCategory(@PathVariable Long categoryId) {

        return productService.getProductsByCategory(categoryId);
    }


}
