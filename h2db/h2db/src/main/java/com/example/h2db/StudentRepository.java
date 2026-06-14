package com.example.h2db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends
        JpaRepository<Student,Long> { }

//JpaRepository<Student,Long>
//JpaRepository is a spring data jpa interface that already has all the common CRUD methods built in
//By extending it,your studentrepository automatically gets methods like:
// save(student s) ->insert/update a student
// findAll() -> get all students
//findById(Long id) -> get one student
//deleteById(Long id) -> delete a student
//you dont need to write sql or implement  these methods yourself -> spring generates them at time

//2.<Student,Long>
//the first type parameter (student) tells JPA which entity this repository manages.
//->> Its ties to your student table
//the second type parameter (Long) tells JPA the type of the primary key(id)
//->> Since your student entity has private Long id;,you specify Long.

//3.public interface StudentRepository
//Its an interface,not a class
//you dont write any code inside -->> spring boot automatically creates a working implementation at runtime
