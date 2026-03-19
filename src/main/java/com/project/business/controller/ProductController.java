package com.project.business.controller;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

import jakarta.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
    public String view(Model model, Principal principal) {

        List<Product> list = service.getAllProducts();

        double totalValue = list.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();

        // ✅ NEW DASHBOARD LOGIC
        long lowStockCount = list.stream()
                .filter(p -> p.getQuantity() < 5)
                .count();

        double maxPrice = list.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0);

        model.addAttribute("products", list);
        model.addAttribute("product", new Product());
        model.addAttribute("totalProducts", list.size());
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("lowStockCount", lowStockCount); // NEW
        model.addAttribute("maxPrice", maxPrice); // NEW

        model.addAttribute("username", principal != null ? principal.getName() : "Guest");

        model.addAttribute("names", list.stream().map(Product::getName).toList());
        model.addAttribute("quantities", list.stream().map(Product::getQuantity).toList());

        return "products";
    }

    @PostMapping("/save")
    public String save(Product p) {
        service.save(p);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model, Principal principal) {

        Product p = service.getById(id);
        List<Product> list = service.getAllProducts();

        double totalValue = list.stream()
                .mapToDouble(pr -> pr.getPrice() * pr.getQuantity())
                .sum();

        // ✅ SAME DASHBOARD LOGIC HERE ALSO
        long lowStockCount = list.stream()
                .filter(pr -> pr.getQuantity() < 5)
                .count();

        double maxPrice = list.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0);

        model.addAttribute("product", p);
        model.addAttribute("products", list);
        model.addAttribute("totalProducts", list.size());
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("lowStockCount", lowStockCount);
        model.addAttribute("maxPrice", maxPrice);

        model.addAttribute("username", principal != null ? principal.getName() : "Guest");

        model.addAttribute("names", list.stream().map(Product::getName).toList());
        model.addAttribute("quantities", list.stream().map(Product::getQuantity).toList());

        return "products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace(); // helps debug
        }
        return "redirect:/products";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model, Principal principal) {

        List<Product> list = service.search(keyword);

        double totalValue = list.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();

        long lowStockCount = list.stream()
                .filter(p -> p.getQuantity() < 5)
                .count();

        double maxPrice = list.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0);

        model.addAttribute("products", list);
        model.addAttribute("product", new Product());
        model.addAttribute("totalProducts", list.size());
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("lowStockCount", lowStockCount);
        model.addAttribute("maxPrice", maxPrice);

        model.addAttribute("username", principal != null ? principal.getName() : "Guest");

        model.addAttribute("names", list.stream().map(Product::getName).toList());
        model.addAttribute("quantities", list.stream().map(Product::getQuantity).toList());

        return "products";
    }

    @GetMapping("/filter")
    public String filter(@RequestParam String category, Model model, Principal principal) {

        List<Product> list = service.getByCategory(category);

        double totalValue = list.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();

        long lowStockCount = list.stream()
                .filter(p -> p.getQuantity() < 5)
                .count();

        double maxPrice = list.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0);

        model.addAttribute("products", list);
        model.addAttribute("product", new Product());
        model.addAttribute("totalProducts", list.size());
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("lowStockCount", lowStockCount);
        model.addAttribute("maxPrice", maxPrice);

        model.addAttribute("username", principal != null ? principal.getName() : "Guest");

        model.addAttribute("names", list.stream().map(Product::getName).toList());
        model.addAttribute("quantities", list.stream().map(Product::getQuantity).toList());

        return "products";
    }

    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {

        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=products.xlsx");

        List<Product> list = service.getAllProducts();

        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Products");

        int rowCount = 0;
        Row header = sheet.createRow(rowCount++);
        header.createCell(0).setCellValue("Name");
        header.createCell(1).setCellValue("Price");
        header.createCell(2).setCellValue("Quantity");

        for (Product p : list) {
            Row row = sheet.createRow(rowCount++);
            row.createCell(0).setCellValue(p.getName());
            row.createCell(1).setCellValue(p.getPrice());
            row.createCell(2).setCellValue(p.getQuantity());
        }

        wb.write(response.getOutputStream());
        wb.close();
    }
}