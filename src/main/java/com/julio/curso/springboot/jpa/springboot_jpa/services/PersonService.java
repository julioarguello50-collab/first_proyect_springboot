package com.julio.curso.springboot.jpa.springboot_jpa.services;

import java.util.List;
import java.util.Optional;

import com.julio.curso.springboot.jpa.springboot_jpa.entities.Person;

public interface PersonService {

    public Person create(Person objPerson);

    public Person update(Person objPerson);

    public boolean delete(Person objPerson);

    // public boolean deleteLambda(Person obPerson);

    // Query personalizadas
    public List<Person> findAll();

    public void findOne();

    public void ListPersons();

    Optional<Person> findById(Long id);

    public Object personFindById(Long id);
}
