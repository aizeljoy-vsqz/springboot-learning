package com.example.studentservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String course;
    private Double grade;

    // Default Constructor (required by the JPA)
    public Student(){

    }

    // Constructor with fields (without id - database generates it)
    public Student(String name, String course, Double grade){
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    // Getters
    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getCourse(){
        return course;
    }
    public Double getGrade(){
        return grade;
    }

    // Setters
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setCourse(String course){
        this.course = course;
    }
    public void setGrade(Double grade){
        this.grade = grade;
    }
}
