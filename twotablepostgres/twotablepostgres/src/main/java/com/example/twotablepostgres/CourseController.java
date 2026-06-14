package com.example.twotablepostgres;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/studnts")
public class CourseController {
    private final CourseRepository crepo;
    public CourseController(CourseRepository crepo){
        this.crepo=crepo;
    }

    @GetMapping
    public List<Course> getAll(){
        return crepo.findAll();
    }

    @PostMapping
    public Course add(@RequestBody Course c){
        return crepo.save(c);
    }
}
