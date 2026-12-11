package com.example.studentservice.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequestDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Course is required")
    private String course;

    @NotNull(message = "Grade is required")
    @DecimalMin(value = "1.0", message = "Grade must be at least 1.0")
    @DecimalMax(value = "5.0", message = "Grade must be at most 5.0")
    private Double grade;

    public StudentRequestDTO() {}
    public StudentRequestDTO(String name, String course, Double grade){
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    public String getName(){ return name; }
    public String getCourse() { return course; }
    public Double getGrade() { return grade; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setGrade (Double grade) { this.grade = grade; }

}
