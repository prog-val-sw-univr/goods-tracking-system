package it.univr.gts.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import it.univr.gts.model.ProductCategory;

// Ponte con il DB: CrudRepository genera automaticamente le query SQL (save, findAll, count, delete...)
public interface ProductCategoryRepository extends CrudRepository<ProductCategory, Long> {
    
    Optional<ProductCategory> findByName(String name);
}