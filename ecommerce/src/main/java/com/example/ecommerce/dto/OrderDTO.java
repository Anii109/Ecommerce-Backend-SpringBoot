package com.example.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@AllArgsConstructor
public class OrderDTO {

    private Long id;
    private Long userId;
    private double totalAmount;
    private LocalDateTime orderDate;
    private String status;
    private List<OrderItemDTO> items;


}
