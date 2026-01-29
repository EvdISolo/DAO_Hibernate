package com.example.DAO._Hibernate.controller;

import com.example.DAO._Hibernate.entity.Person;
import com.example.DAO._Hibernate.entity.PersonId;
import com.example.DAO._Hibernate.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    @Autowired
    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    @GetMapping("/all")
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }


    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam("city") String city) {
        return personRepository.findByCityOfLiving(city);
    }


    @GetMapping("/younger-than")
    public List<Person> getPersonsYoungerThan(@RequestParam("age") int age) {
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }


    @GetMapping("/by-name-surname")
    public ResponseEntity<Person> getPersonByNameAndSurname(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname) {

        Optional<Person> person = personRepository.findByNameAndSurname(name, surname);

        return person
                .map(value -> ResponseEntity.ok().body(value))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @GetMapping("/{name}/{surname}/{age}")
    public ResponseEntity<Person> getPersonById(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age) {

        PersonId id = new PersonId(name, surname, age);
        Optional<Person> person = personRepository.findById(id);

        return person
                .map(value -> ResponseEntity.ok().body(value))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person savedPerson = personRepository.save(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPerson);
    }

    @PutMapping("/{name}/{surname}/{age}")
    public ResponseEntity<Person> updatePerson(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age,
            @RequestBody Person personDetails) {

        PersonId id = new PersonId(name, surname, age);

        return personRepository.findById(id)
                .map(existingPerson -> {

                    existingPerson.setPhoneNumber(personDetails.getPhoneNumber());
                    existingPerson.setCityOfLiving(personDetails.getCityOfLiving());

                    Person updatedPerson = personRepository.save(existingPerson);
                    return ResponseEntity.ok(updatedPerson);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{name}/{surname}/{age}")
    public ResponseEntity<Void> deletePerson(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age) {

        PersonId id = new PersonId(name, surname, age);

        if (personRepository.existsById(id)) {
            personRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}