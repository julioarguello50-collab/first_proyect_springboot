package com.julio.curso.springboot.jpa.springboot_jpa.repositories;

import java.util.List;

import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.julio.curso.springboot.jpa.springboot_jpa.dto.PersonDTO;
import com.julio.curso.springboot.jpa.springboot_jpa.entities.Person;

public interface PersonRepository extends CrudRepository<Person, Long> {

    List<Person> findByProgrammingLanguage(String programmingLanguage);

    @Query("select p from Person p where mod(p.id,2)= 0")
    List<Person> findByModId();

    @Query("select p.name,p.programmingLanguage from Person p")
    List<Object[]> fetchPersonValue();

    @Query("select p from Person p where p.name = ?1")
    List<Person> findOneName(String name);

    @Query("select p from Person p where p.name like %?1%")
    List<Person> findOneLikeName(String Name);// metodo para buscar nombres por palabras cortas o incompletas como un
                                              // buscador

    @Query("select p.id, p.name, p.lastname, p.programmingLanguage from Person p where p.id = ?1")
    Object personFindById(Long id);

    //consulta JPQL
    @Query("select new com.julio.curso.springboot.jpa.springboot_jpa.dto.PersonDTO(p.name,p.lastname) from Person p")
    List<PersonDTO> findAllPersonDto();

    @Query("select distinct(p.programmingLanguage) from Person p")
    List<String> findAllProgramming_language();

    @Query("select concat(p.name, '',p.lastname) from Person p")
    List<String> findAllConcat();

    @Query("select upper(p.name) from Person p")
    List<String> findAllUpper();

    @Query("select lowe(p.name) from Person p")
    List<String> findAllLowe();

    @Query("select p from Person p where p.id between 2 and 5")
    List<Person> findAllBetween();

    @Query("select p from Person p where p.name between ?1 and ?2")
    List<Person> findAllBetweenString(String c1,String c2);

    @Query("select p from Person p order by id")
    List<Person> findAllOrderBy();

    @Query("select p from Person p where p.name between ?1 and ?2 order by p.name")
    List<Person> findAllOrderByName(String c1,String c2);

    @Query("select count(p) from Person p")
    Long findCountRow();

    @Query("select min(p.id) from Person p")
    Long findCountMin();

    @Query("select max(p.id) from Person p")
    Long findCountMax();

    @Query("select p.name,length(p.name) from Person p")
    List<Object[]> findAllNameLength();

    @Query("select min(length(p.name)) from Person p")
    Integer findAllMinLength();

    @Query("select max(length(p.name)) from Person p")
    Integer findAllMaxLength();

    @Query("select min(p.id), max(p.id), sum(p.id), avg(length(p.name)), count(p.id) from Persons p")
    Object[] findAllAgregationFunction();

    //subQuery
    @Query("select p.name,length(p.name) from Person p where length(p.name) = (select min(length(p.name)) from Person p)")
    List<Object[]> findAllSubQueryName();

    @Query("select p from Person p where p.id = (select max(p.id) from Person p)")
    Optional<Person> findSubQueryLastRegistration();

    @Query("select p from Person p where p.id in (?1)")
    List<Person> findSubQueryPersonByIds(List<Long> objList);

}
