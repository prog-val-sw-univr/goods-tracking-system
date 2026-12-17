package it.univr.gts.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Entity JPA: mappa questa classe sulla tabella PRODUCT_CATEGORY del DB
@Entity
public class ProductCategory {

    // Chiave primaria generata automaticamente dal DB (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    // Costruttore vuoto obbligatorio richiesto da JPA per ricostruire gli oggetti dal DB
    protected ProductCategory() {}

    public ProductCategory(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}