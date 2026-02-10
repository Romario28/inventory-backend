package com.inventory.backend.controller;

import com.inventory.backend.entity.Advertisement;
import com.inventory.backend.service.AdvertisementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ads")
@CrossOrigin(origins = "http://localhost:3000")
public class AdvertisementController {

    @Autowired
    private AdvertisementService service;

    @GetMapping
    public List<Advertisement> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Advertisement create(@RequestBody Advertisement ad) {
        return service.create(ad);
    }

    @PutMapping("/{id}")
    public Advertisement update(@PathVariable Long id, @RequestBody Advertisement ad) {
        return service.update(id, ad);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}