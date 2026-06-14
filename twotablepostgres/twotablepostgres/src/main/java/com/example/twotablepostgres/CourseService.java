package com.example.twotablepostgres;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.List;
@Service
public class CourseService {
        private final CourseRepository crepo;

        public CourseService(CourseRepository crepo) {
            this.crepo = crepo;
        }

        public List<Course> getAllStudents() {
            return crepo.findAll();
        }

        public Course saveStudent(Course student) {
            return crepo.save(student);
        }



}
