package com.project.business.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.project.business.model.Product;
import com.project.business.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public String view(Model model) {
        model.addAttribute("products", service.getAllProducts());
        model.addAttribute("product", new Product());
        return "products";
    }

    @PostMapping("/save")
    public String save(Product p) {
        service.save(p);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/products";
    }
}