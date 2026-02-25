package com.example.ecommerce.repository;

import com.example.ecommerce.entity.cart;
import com.example.ecommerce.entity.cartItem;
import com.example.ecommerce.entity.product;
import com.example.ecommerce.entity.users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepo extends JpaRepository<cartItem, Long> {

    Optional<cartItem> findByCartAndProduct(cart cart, product product);

    void deleteByCartIdAndProductId(Long id, Long productId);

    List<cartItem> findByCart(cart cart);

    void deleteAllByCart(cart cart);

}
