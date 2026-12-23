package it.univr.gts;

import it.univr.gts.model.Role;
import it.univr.gts.repository.UserRepository;
import it.univr.gts.model.Person;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import it.univr.gts.model.ProductCategory;
import it.univr.gts.repository.ProductCategoryRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class GtsApplication {

    public static void main(String[] args) {
        SpringApplication.run(GtsApplication.class, args);
    }

    // Eseguito automaticamente all'avvio: popola il DB H2 (che parte vuoto in memoria) con dati di prova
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

    @Bean
    public CommandLineRunner init2(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new Person("shipment_manager", passwordEncoder.encode("password"), Role.SHIPMENT_MANAGER));
                userRepository.save(new Person("goods_guardian", passwordEncoder.encode("password"), Role.GOODS_GUARDIAN));
                userRepository.save(new Person("consumer", passwordEncoder.encode("password"), Role.CONSUMER));
                userRepository.save(new Person("certification_authority", passwordEncoder.encode("password"), Role.CERTIFICATION_AUTHORITY));
                userRepository.save(new Person("iot_officer", passwordEncoder.encode("password"), Role.IOT_OFFICER));
            }
        };
    }
}