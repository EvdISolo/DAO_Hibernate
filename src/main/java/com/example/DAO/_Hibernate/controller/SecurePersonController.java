package com.example.DAO._Hibernate.controller;

import com.example.DAO._Hibernate.entity.Person;
import com.example.DAO._Hibernate.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;
import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class SecurePersonController {

    private final PersonRepository personRepository;

    @Autowired
    public SecurePersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    @GetMapping("/read-only")
    @Secured("READ")
    public ResponseEntity<String> readOnlyMethod() {
        return ResponseEntity.ok("Этот метод доступен только пользователям с ролью READ");
    }


    @PostMapping("/write-only")
    @RolesAllowed("WRITE")
    public ResponseEntity<String> writeOnlyMethod() {
        return ResponseEntity.ok("Этот метод доступен только пользователям с ролью WRITE");
    }


    @DeleteMapping("/write-or-delete")
    @PreAuthorize("hasRole('WRITE') or hasRole('DELETE')")
    public ResponseEntity<String> writeOrDeleteMethod() {
        return ResponseEntity.ok("Этот метод доступен пользователям с ролью WRITE или DELETE");
    }


    @GetMapping("/my-info")
    public ResponseEntity<String> myInfoMethod(@RequestParam String username) {
        // Получаем текущего аутентифицированного пользователя
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();


        if (authentication.getName().equals(username)) {
            return ResponseEntity.ok("Привет, " + username + "! Это твоя личная информация.");
        } else {
            return ResponseEntity.status(403).body("Доступ запрещен. Вы запрашиваете чужую информацию.");
        }
    }


    @GetMapping("/all-secure")
    @Secured("READ")
    public ResponseEntity<List<Person>> getAllPersonsSecure() {
        List<Person> persons = personRepository.findAll();
        return ResponseEntity.ok(persons);
    }


    @GetMapping("/post-auth-example")
    @PostAuthorize("returnObject.body != null")
    public ResponseEntity<Person> postAuthExample(@RequestParam String name,
                                                  @RequestParam String surname) {
        return personRepository.findByNameAndSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}