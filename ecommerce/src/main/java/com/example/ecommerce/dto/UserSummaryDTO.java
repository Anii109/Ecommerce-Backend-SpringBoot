package com.example.ecommerce.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserSummaryDTO {
    private Long id;
    private String name;
    private String email;

}
