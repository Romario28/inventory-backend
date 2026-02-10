package com.inventory.backend.controller;

import com.inventory.backend.entity.Sale;
import com.inventory.backend.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "http://localhost:3000")
public class SaleController {

    @Autowired
    private SaleService service;

    @GetMapping
    public List<Sale> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Sale create(@RequestBody Sale sale) {
        return service.create(sale);
    }

    @PutMapping("/{id}")
    public Sale update(@PathVariable Long id, @RequestBody Sale sale) {
        return service.update(id, sale);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}