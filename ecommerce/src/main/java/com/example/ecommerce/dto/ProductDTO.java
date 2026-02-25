package com.example.ecommerce.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductDTO {


    private Long id;
    private String name;
    private double price;
    private Long categoryId;





}
