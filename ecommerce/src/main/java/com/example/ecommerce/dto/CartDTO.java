package com.example.ecommerce.dto;

import com.example.ecommerce.entity.cartItem;
import com.example.ecommerce.entity.users;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;


@Getter
@AllArgsConstructor
public class CartDTO {


    private Long id;
    private UserSummaryDTO user;
    private List<CartItemDTO> items;


}
