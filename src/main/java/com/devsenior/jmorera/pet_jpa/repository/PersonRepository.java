package com.devsenior.jmorera.pet_jpa.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.jmorera.pet_jpa.model.entity.Person;


public interface PersonRepository extends JpaRepository<Person, Long> {


    Optional<Person> findbyEmail(String email);
    
    List<Person> findByEmailContainsOrdeByName(String domain);

    
}
