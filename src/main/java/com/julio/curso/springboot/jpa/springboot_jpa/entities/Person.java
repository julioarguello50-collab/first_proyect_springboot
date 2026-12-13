package com.julio.curso.springboot.jpa.springboot_jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "persons")
public class Person {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)//el id se generera secuencial mente
    private Long id;

    private String name;//en la base de datos cuando el nombre de la tabla se llamara igual que nuestro atributo en java no se hace falta indicar su nombre spring lo tomara del atributo en java
    private String lastname;

    @Column(name = "programming_language")
    private String programmingLanguage;
    //cuando se usa camelCase aqui si se indica el nombre de la columna para la BDD usando snake_case
    
    public Person() {
    }
    
    public Person(Long id, String name, String lastname, String programmingLanguage) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.programmingLanguage = programmingLanguage;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    public String getProgrammingLanguage() {
        return programmingLanguage;
    }
    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Person{");
        sb.append("id=").append(id);
        sb.append(", name=").append(name);
        sb.append(", lastname=").append(lastname);
        sb.append(", programmingLanguage=").append(programmingLanguage);
        sb.append('}');
        return sb.toString();
    }



    
}
