package com.example.studentservice.dto;

public class StudentRequestDTO {
    private String name;
    private String course;
    private Double grade;

    // Constructor
    public StudentRequestDTO(){

    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public Double getGrade() {
        return grade;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }
}
