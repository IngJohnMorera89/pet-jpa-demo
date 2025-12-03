package com.devsenior.jmorera.pet_jpa.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devsenior.jmorera.pet_jpa.model.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

    Optional<Person> findByEmail(String email);

    public List<Person> findByEmailContainsOrderByName(String domain);

    // JPQL - JPA Query Language
    // || --> Concatena en SQL: "310" || "%" => LIKE "310 " -> EMPIEZA CON 3 SIGUE
    // UN 1, LUEGO UN 0 Y DESPUES O MAS CARACTERES

    @Query("""
            SELECT p
            FROM Person p
            WHERE p.email = :correo
            and p.phone like :telefono ||'%'
            and UPPER(p.name) =UPPER(:NOMBRE)
            and p.salary < :salario
            ORDER BY p.phone, p.email, p.id

            """)
    List<Person> findbyMonthReportPeople(String email, String phone, String name, Double salary);

    // SQL -> Nativas
    @Query(value = """
            SELECT
            FROM people p
            WHERE p.email = :correo
            and p.phone like :telefono ||'%'
            and UPPER(p.name) =UPPER(:NOMBRE)
            and p.salary < :salario
            ORDER BY p.phone, p.email, p.id

            """, nativeQuery = true)
    List<Person> findbyMonthReportPeopleNative(String email, String phone, String name, Double salary);
}
