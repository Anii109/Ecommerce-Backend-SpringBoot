package com.example.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ecommerce.entity.category;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoryRepo extends JpaRepository<category, Long> {


}
