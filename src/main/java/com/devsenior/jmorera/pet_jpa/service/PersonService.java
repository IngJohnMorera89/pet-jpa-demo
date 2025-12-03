package com.devsenior.jmorera.pet_jpa.service;

import java.util.List;

import com.devsenior.jmorera.pet_jpa.model.dto.PersonDto;

public interface PersonService {

    List<PersonDto> getAll();

    PersonDto create(PersonDto person);

    List<PersonDto> getByEmailDomain(String domain);

}