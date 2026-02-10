package com.inventory.backend.service;

import com.inventory.backend.entity.Product;
import com.inventory.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id: " + id));
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public Product update(Long id, Product product) {
        Product existing = getById(id);
        existing.setNom(product.getNom());
        existing.setCategorie(product.getCategorie());
        existing.setQuantite(product.getQuantite());
        existing.setUnite(product.getUnite());
        existing.setPrixAchat(product.getPrixAchat());
        existing.setPrixVente(product.getPrixVente());
        existing.setSeuil(product.getSeuil());
        existing.setImage(product.getImage());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Product> getLowStock() {
        return repository.findLowStockProducts();
    }
}