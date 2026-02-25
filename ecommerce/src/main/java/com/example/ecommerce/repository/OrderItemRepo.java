package com.example.ecommerce.repository;

import com.example.ecommerce.entity.cart;
import com.example.ecommerce.entity.orderItem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderItemRepo extends JpaRepository<orderItem, Long> {

}
