package it.univr.gts.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import it.univr.gts.model.ProductCategory;

public interface ProductCategoryRepository extends CrudRepository<ProductCategory, Long> {
    
    Optional<ProductCategory> findByNome(String nome);
}