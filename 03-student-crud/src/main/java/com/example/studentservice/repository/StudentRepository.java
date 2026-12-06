package com.example.studentservice.repository;

import com.example.studentservice.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // That's it! Spring Data JPA generates all CRUD methods for you:
    // findAll(), findById(), save(), deleteById(), count(), existsById()
}
