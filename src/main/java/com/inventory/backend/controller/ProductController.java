package com.inventory.backend.controller;

import com.inventory.backend.entity.Product;
import com.inventory.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return service.update(id, product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStock() {
        return service.getLowStock();
    }

    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        List<Product> products = service.getAll();
        Map<String, Object> stats = new HashMap<>();

        double totalValue = products.stream()
                .mapToDouble(p -> p.getQuantite() * p.getPrixVente())
                .sum();

        stats.put("totalValue", totalValue);
        stats.put("lowStockCount", service.getLowStock().size());
        stats.put("totalProducts", products.size());

        return stats;
    }
}