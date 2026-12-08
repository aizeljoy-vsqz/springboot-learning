package com.example.studentservice.controller;

import com.example.studentservice.dto.StudentRequestDTO;
import com.example.studentservice.dto.StudentResponseDTO;
import com.example.studentservice.model.Student;
import com.example.studentservice.service.StudentService;
import jakarta.validation.Valid;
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

    // DELETE /api/students/{id} - delete a student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();

    }

    //---->>> With DTO Layer

    // POST
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO request){
        StudentResponseDTO created = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET by id
    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    // GET all student
    @GetMapping
    public List<StudentResponseDTO> getAllStudents(){
        return studentService.getAllStudent();
    }

    // PUT
    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO request){
        return studentService.updateStudent(id, request);
    }

    // GET /api/students/search/name/{name}
    @GetMapping("search/name/{name}")
    public List<StudentResponseDTO> getStudentByName(@PathVariable String name){
        return studentService.getStudentByName(name);
    }

    // GET /api/students/search/course/{course}
    @GetMapping("search/course/{course}")
    public List<StudentResponseDTO> getStudentByCourse(@PathVariable String course){
        return studentService.getStudentByCourse(course);
    }

    // GET /api/students/search/name-contains?keyword=Juan
    @GetMapping("search/name-contains")
    public List<StudentResponseDTO> getStudentByNameContaining(@RequestParam String keyword){
        return studentService.getStudentByNameContaining(keyword);
    }

    // GET /api/students/search/grade-above?grade=2.0
    @GetMapping("/search/grade-above")
    public List<StudentResponseDTO> getStudentWithGradeAbove(@RequestParam Double grade){
        return studentService.findStudentWithGradeGreaterThan(grade);
    }

    // GET /api/students/search/course-count?course=Computer Science
    @GetMapping("/search/course-count")
    public long countStudentByCourse(@RequestParam String course){
        return studentService.countStudentByCourse(course);
    }
}
