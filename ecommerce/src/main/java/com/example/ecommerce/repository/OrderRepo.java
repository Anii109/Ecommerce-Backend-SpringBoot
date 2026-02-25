package com.example.ecommerce.repository;

import com.example.ecommerce.entity.orders;
import com.example.ecommerce.entity.users;
import jakarta.persistence.criteria.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface OrderRepo extends JpaRepository<orders, Long> {
    List<orders> findByUserId(Long userId);

    List<orders> findByUser(users user);
    Optional<orders> findById(Long id);

}
