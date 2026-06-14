package com.example.twotablepostgres;

import java.util.List;
import org.springframework.stereotype.Service;

@Service

public class StudentService {

    private final StudentRepository srepo;

        public StudentService(StudentRepository srepo) {
            this.srepo = srepo;
        }

        public List<Student> getAllStudents() {
            return srepo.findAll();
        }

        public Student saveStudent(Student student) {
            return srepo.save(student);
        }

}
