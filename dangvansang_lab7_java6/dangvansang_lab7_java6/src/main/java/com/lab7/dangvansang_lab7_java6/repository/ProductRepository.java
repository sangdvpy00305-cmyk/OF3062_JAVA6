package com.lab7.dangvansang_lab7_java6.repository;

import com.lab7.dangvansang_lab7_java6.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    long countByCategoryId(Integer categoryId);
}
