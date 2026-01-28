package com.example.DAO._Hibernate.controller;



import com.example.DAO._Hibernate.entity.Person;
import com.example.DAO._Hibernate.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    @Autowired
    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam("city") String city) {
        return personRepository.getPersonsByCity(city);
    }


    @GetMapping("/all")
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    @GetMapping("/older-than")
    public List<Person> getPersonsOlderThan(@RequestParam("age") int age) {
        return personRepository.findPersonsOlderThan(age);
    }
}