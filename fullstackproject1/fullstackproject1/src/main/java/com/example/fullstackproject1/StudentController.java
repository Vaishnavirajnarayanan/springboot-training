package com.example.fullstackproject1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;
    @PostMapping
    public Student create(@RequestBody Student s) {
        if (s.getCourses() != null) {
            for (Course c : s.getCourses()) {
                c.setStudent(s);
            }
        }
        return service.save(s);
    }
    @GetMapping
    public List<Student>all(){
        return service.all();
    }
}
