package com.example.ecommerce.dto;


import com.example.ecommerce.entity.product;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderItemDTO {
    private Long id;
    private product products;
    private int quantity;
    private double price;


}
