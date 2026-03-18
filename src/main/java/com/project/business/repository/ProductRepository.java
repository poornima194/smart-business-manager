package com.project.business.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.business.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByNameContaining(String keyword);
}