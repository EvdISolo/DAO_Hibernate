package com.example.DAO._Hibernate.repository;




import com.example.DAO._Hibernate.entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {

        String jpql = "SELECT p FROM Person p WHERE p.cityOfLiving = :city";


        TypedQuery<Person> query = entityManager.createQuery(jpql, Person.class);


        query.setParameter("city", city);


        return query.getResultList();
    }


    public List<Person> findAll() {
        return entityManager.createQuery("SELECT p FROM Person p", Person.class)
                .getResultList();
    }

    public List<Person> findPersonsOlderThan(int age) {
        return entityManager.createQuery(
                        "SELECT p FROM Person p WHERE p.age > :age ORDER BY p.age DESC",
                        Person.class)
                .setParameter("age", age)
                .getResultList();
    }
}