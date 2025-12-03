package com.devsenior.jmorera.pet_jpa.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.devsenior.jmorera.pet_jpa.model.dto.PersonDto;
import com.devsenior.jmorera.pet_jpa.service.PersonService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonService personservice;

    public PersonController(PersonService personservice) {
        this.personservice = personservice;
    }

    @GetMapping
    public List<PersonDto> getAllPeople() {
        return personservice.getAll();
    }

    @PostMapping
    public PersonDto createPerson(@RequestBody PersonDto info) {

        return personservice.create(info);
    }

    @GetMapping("domain") // localhost:8080/api/people/domain?domain=gmail.com
    public List<PersonDto> getAllByEmailDomain(@RequestParam String domain) {
        return personservice.getByEmailDomain(domain);
    }

}
