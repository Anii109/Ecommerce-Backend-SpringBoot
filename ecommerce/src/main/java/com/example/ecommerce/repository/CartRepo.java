package com.example.ecommerce.repository;

import com.example.ecommerce.entity.cart;
import com.example.ecommerce.entity.users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepo extends JpaRepository<cart, Long> {
    Optional<cart> findByUser(users user);

    Optional<cart> findByUserId(Long userId);

}
