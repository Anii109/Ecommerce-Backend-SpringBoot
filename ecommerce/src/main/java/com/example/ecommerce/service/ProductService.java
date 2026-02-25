package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.category;
import com.example.ecommerce.entity.product;
import com.example.ecommerce.repository.CategoryRepo;
import com.example.ecommerce.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class ProductService {


    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;

    public ProductService(ProductRepo productRepo, CategoryRepo categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }


    //Get method
    public ProductDTO getProductById(Long productId) {
     product p=productRepo.findById(productId).orElseThrow(()-> new RuntimeException("PRODUCT NOT FOUND"));

        return new ProductDTO(
                p.getId(),p.getName(),p.getPrice(),p.getCategory().getId()
        );
    }


    public product addProduct(product p, Long categoryId) {

        category c=categoryRepo.findById(categoryId).orElseThrow(()->new RuntimeException("CATEGORY NOT FOUND"));
        p.setCategory(c);
        return productRepo.save(p);

    }

    //Get method
    public List<ProductDTO> getAllProduct() {

        return productRepo.findAll()
                .stream()
                .map(p->new ProductDTO(
                p.getId(),
                p.getName(),
                p.getPrice(),
                p.getCategory().getId()
        ))
                .collect((Collectors.toList()));
    }

    //Get method
    public List<ProductDTO> getProductsByCategory(Long categoryId) {
        return productRepo.findByCategoryId(categoryId)
                .stream()
                .map(p-> new ProductDTO(
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        categoryId
                ))
                .collect(Collectors.toList());

    }
}
