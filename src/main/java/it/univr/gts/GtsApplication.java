package it.univr.gts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GtsApplication {
    public static void main(String[] args) {
        SpringApplication.run(GtsApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ProductCategoryRepository repository) {
        return args -> {
            repository.save(new ProductCategory("Farmaco"));
            repository.save(new ProductCategory("Vino"));
            repository.save(new ProductCategory("Elettronica"));
        };
    }
}
