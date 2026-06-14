package com.example.h2db;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    public Student(){} //required by JPA (Hibernate uses it internally)  java persistence api
    public Student(String name){  //convienience constructor for quick object creation
        this.name=name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
