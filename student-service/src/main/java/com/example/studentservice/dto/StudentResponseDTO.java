package com.example.studentservice.dto;

public class StudentResponseDTO {
    private Long id;
    private String name;
    private String course;
    private Double grade;

    // Constructor
    public StudentResponseDTO(Long id, String name, String course, Double grade) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    // Getter
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public Double getGrade() {
        return grade;
    }
}
