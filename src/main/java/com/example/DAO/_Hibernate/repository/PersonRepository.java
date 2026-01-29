package com.example.DAO._Hibernate.repository;

import com.example.DAO._Hibernate.entity.Person;
import com.example.DAO._Hibernate.entity.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {


    List<Person> findByCityOfLiving(String city);

    // 2. Метод для поиска по возрасту (меньше указанного, отсортировано по возрастанию)
    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    // 3. Метод для поиска по имени и фамилии (возвращает Optional)
    Optional<Person> findByNameAndSurname(String name, String surname);


}