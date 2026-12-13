package it.univr.gts;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import it.univr.gts.model.ProductCategory;
import it.univr.gts.repository.ProductCategoryRepository;

@SpringBootApplication
public class GtsApplication {

    public static void main(String[] args) {
        SpringApplication.run(GtsApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(ProductCategoryRepository categoryRepo) {
        return args -> {
            if (categoryRepo.count() == 0) {
                categoryRepo.save(new ProductCategory("Farmaco"));
                categoryRepo.save(new ProductCategory("Vino"));
                categoryRepo.save(new ProductCategory("Elettronica"));
            }
        };
    }   
}