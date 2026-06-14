package com.example.twotablepostgres;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/studnts")
public class StudentController {
    private final StudentRepository srepo;
    public StudentController(StudentRepository srepo){
        this.srepo=srepo;
    }

    @GetMapping
    public List<Student> getAll(){
        return srepo.findAll();
    }

    @PostMapping
    public Student add(@RequestBody Student s){
        return srepo.save(s);
    }


}
