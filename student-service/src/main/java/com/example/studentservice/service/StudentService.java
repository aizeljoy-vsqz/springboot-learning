package com.example.studentservice.service;

import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    // Constructor Injection — Spring injects the repository
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    // GET all students
    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    // GET one student by ID
    public Student getStudentById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Student not found with id: " + id));
    }

    // POST — create new student
    public Student createStudent(Student student){
        return studentRepository.save(student);
    }

    // PUT — update existing student
    public Student updateStudent(Long id, Student updateSudent){
        Student existing = getStudentById(id);
        existing.setName(updateSudent.getName());
        existing.setCourse(updateSudent.getCourse());
        existing.setGrade(updateSudent.getGrade());
        return studentRepository.save(existing);
    }

    // DELETE
    public void deleteStudent(Long id){
        Student existing = getStudentById(id);
        studentRepository.deleteById(existing.getId());
    }
}
