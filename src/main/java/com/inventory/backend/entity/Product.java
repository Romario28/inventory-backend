package com.inventory.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String categorie;

    @Column(nullable = false)
    private Double quantite;

    @Column(nullable = false)
    private String unite;

    @Column(nullable = false)
    private Double prixAchat;

    @Column(nullable = false)
    private Double prixVente;

    @Column(nullable = false)
    private Double seuil;

    @Column(length = 500)
    private String image;
}