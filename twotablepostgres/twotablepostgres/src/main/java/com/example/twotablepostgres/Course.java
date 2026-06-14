package com.example.twotablepostgres;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cid;
    private String cname;
    private Long sid;

    public Course() { }

    public Course(String cname){
        this.cname=cname;
    }

    public String getCname(){
        return cname;
    }

    public Long getCid(){
        return cid;
    }

    public void setCname(String cname){
        this.cname=cname;
    }


}
