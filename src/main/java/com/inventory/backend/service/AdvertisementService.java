package com.inventory.backend.service;

import com.inventory.backend.entity.Advertisement;
import com.inventory.backend.repository.AdvertisementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdvertisementService {

    @Autowired
    private AdvertisementRepository repository;

    public List<Advertisement> getAll() {
        return repository.findAll();
    }

    public Advertisement create(Advertisement ad) {
        return repository.save(ad);
    }

    public Advertisement update(Long id, Advertisement ad) {
        ad.setId(id);
        return repository.save(ad);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}