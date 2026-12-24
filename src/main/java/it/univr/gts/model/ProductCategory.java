package it.univr.gts.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Entity JPA: mappa questa classe sulla tabella PRODUCT_CATEGORY del DB
@Entity
@Table(name = "product_category")
public class ProductCategory {

    // Chiave primaria generata automaticamente dal DB (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
@Column(name = "nome", nullable = false, length = 120, unique = true)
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