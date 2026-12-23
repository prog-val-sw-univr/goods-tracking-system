package it.univr.gts.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import it.univr.gts.model.Person;


public interface UserRepository extends CrudRepository<Person, Long> {
    
    Optional<Person> findByUsername(String username);
}