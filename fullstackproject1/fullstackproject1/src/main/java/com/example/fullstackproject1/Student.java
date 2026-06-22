package com.example.fullstackproject1;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="studnets")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="student_id") //cutom column name
    private Long id;
    @Column(name="student_name",nullable = false,length=100)
    private String name;
    @Column(name="dept_name",nullable = false,length=100)
    private String dept;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name ="profile_id" ,referencedColumnName = "id")
    private Profile profile;
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Course> courses;
}



