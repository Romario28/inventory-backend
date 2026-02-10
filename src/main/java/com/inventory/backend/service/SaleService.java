package com.inventory.backend.service;

import com.inventory.backend.entity.Sale;
import com.inventory.backend.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SaleRepository repository;

    public List<Sale> getAll() {
        return repository.findAll();
    }

    public Sale create(Sale sale) {
        return repository.save(sale);
    }

    public Sale update(Long id, Sale sale) {
        sale.setId(id);
        return repository.save(sale);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}