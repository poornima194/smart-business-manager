package com.project.business.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.business.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // 🔍 Search
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // 📂 Category
    List<Product> findByCategory(String category);
}