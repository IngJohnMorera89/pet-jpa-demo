package com.devsenior.jmorera.pet_jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.jmorera.pet_jpa.model.entity.Dog;
import com.devsenior.jmorera.pet_jpa.model.entity.Dog.DogId;

public interface DogRepository extends JpaRepository<Dog, DogId> {

}
