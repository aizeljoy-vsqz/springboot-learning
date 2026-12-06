package com.example.studentservice.controller;

import com.example.studentservice.dto.StudentRequestDTO;
import com.example.studentservice.dto.StudentResponseDTO;
import com.example.studentservice.model.Student;
import com.example.studentservice.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // GET /api/students - get all students
//    @GetMapping
//    public List<Student> getAllStudents(){
//        return studentService.getAllStudents();
//    }

    // GET /api/students/{id} - get one student
//    @GetMapping("/{id}")
//    public Student getStudentById(@PathVariable Long id){
//        return studentService.getStudentById(id);
//    }

    // POST /api/students - create student
//    @PostMapping
//    public ResponseEntity<Student> createStudent(@RequestBody Student student){
//        Student created = studentService.createStudent(student);
//        return ResponseEntity.status(HttpStatus.CREATED).body(created);
//    }

    // PUT /api/students/{id} - update student
//    @PutMapping("/{id}")
//    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
//        return studentService.updateStudent(id, student);
//    }

    // DELETE /api/students/{id} - delete a student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();

    }

    //---->>> With DTO Layer
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@RequestBody StudentRequestDTO request){
        StudentResponseDTO created = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @GetMapping
    public List<StudentResponseDTO> getAllStudents(){
        return studentService.getAllStudent();
    }

    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(@PathVariable Long id, @RequestBody StudentRequestDTO request){
        return studentService.updateStudent(id, request);
    }

}
