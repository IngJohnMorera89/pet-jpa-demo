package com.devsenior.jmorera.pet_jpa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.jmorera.pet_jpa.model.dto.PersonDto;
import com.devsenior.jmorera.pet_jpa.model.entity.Person;
import com.devsenior.jmorera.pet_jpa.repository.PersonRepository;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public List<PersonDto> getAll() {
        return personRepository.findAll().stream()
                .map(this::toDto)
                .toList();

    }

    public PersonDto getById(Long id) {
        return personRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("No fue encontrada la persona"));
    }

    @Override
    public List<PersonDto> getByEmailDomain(String domain) {

        return personRepository.findByEmailContainsOrderByName(domain).stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public PersonDto create(PersonDto personDto) {
        var entity = toEntity(personDto);

        var newEntity = personRepository.save(entity);

        var response = toDto(newEntity);

        return response;
    }

    private Person toEntity(PersonDto personDto) {
        var entity = new Person();
        entity.setId(personDto.getId());
        entity.setName(personDto.getName());
        entity.setPhone(personDto.getPhone());
        entity.setEmail(personDto.getEmail());
        entity.setSalary(personDto.getSalary());
        return entity;
    }

    private PersonDto toDto(Person p) {

        var dto = new PersonDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPhone(p.getPhone());
        dto.setEmail(p.getEmail());
        dto.setSalary(p.getSalary());

        return dto;

    }

}
