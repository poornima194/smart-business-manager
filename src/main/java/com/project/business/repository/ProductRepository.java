package com.project.business.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.business.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}