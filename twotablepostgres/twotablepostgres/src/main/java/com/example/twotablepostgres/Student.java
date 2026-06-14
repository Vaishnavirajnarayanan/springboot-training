package com.example.twotablepostgres;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sid;
    private String sname;
    private Long cid;

    public Student() { }

    public Student(String sname){
        this.sname=sname;
    }

    public String getSname() {
        return sname;
    }

    public Long getSid() {
        return sid;
    }

    public Long getCid() {
        return cid;
    }

    public void setSname(String sname){
        this.sname=sname;
    }
}
