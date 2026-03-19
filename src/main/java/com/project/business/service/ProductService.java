package com.project.business.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.business.model.Product;
import com.project.business.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public void save(Product p) {
        repo.save(p);
    }

    public void delete(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
        }
    }

    public Product getById(int id) {
        return repo.findById(id).orElse(null);
    }
    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }
    

    public List<Product> search(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }
}