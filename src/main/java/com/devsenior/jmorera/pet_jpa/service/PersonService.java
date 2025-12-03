package com.devsenior.jmorera.pet_jpa.service;

import java.util.List;

import com.devsenior.jmorera.pet_jpa.model.dto.PersonDto;
import com.devsenior.jmorera.pet_jpa.model.entity.Person;

public interface PersonService {

    List<PersonDto> getAll();

    PersonDto create(PersonDto person);

    static List<Person> getEmailsByEmail(String domain) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEmailsByEmail'");
    }
}