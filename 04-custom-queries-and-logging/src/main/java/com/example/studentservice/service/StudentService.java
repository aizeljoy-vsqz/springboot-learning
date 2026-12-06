package com.example.studentservice.service;

import com.example.studentservice.dto.StudentRequestDTO;
import com.example.studentservice.dto.StudentResponseDTO;
import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    // GET all students
//    public List<Student> getAllStudents(){
//        return studentRepository.findAll();
//    }

    // GET one student by ID
//    public Student getStudentById(Long id){
//        return studentRepository.findById(id)
//                .orElseThrow(()-> new RuntimeException("Student not found with id: " + id));
//    }

    // POST - create new student
//    public Student createStudent(Student student){
//        return studentRepository.save(student);
//    }

    // PUT - update existing student
//    public Student updateStudent(Long id, Student updatedStudent){
//        Student existing = getStudentById(id);
//        existing.setName(updatedStudent.getName());
//        existing.setCourse(updatedStudent.getCourse());
//        existing.setGrade(updatedStudent.getGrade());
//
//        return studentRepository.save(existing);
//    }

    // DELETE
//    public void deleteStudent(Long id){
//        Student existing = getStudentById(id);
//        studentRepository.deleteById(existing.getId());
//    }


    //---->>> With DTO Layer
    // entity to dto conversion
    private StudentResponseDTO toDTO(Student student){
        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getCourse(),
                student.getGrade()
        );
    }

    // create student
    public StudentResponseDTO createStudent (StudentRequestDTO dto){
        Student student = new Student(
                dto.getName(),
                dto.getCourse(),
                dto.getGrade()
        );
        return toDTO(studentRepository.save(student));
    }

    // get student by id // used in controller
    public StudentResponseDTO getStudentById (Long id){
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
        return toDTO(student);
    }

    // get student by id // use for this service
    private Student findEntityById (Long id){
        return studentRepository.findById(id)
                . orElseThrow(()-> new RuntimeException("Student not found with id: " + id));
    }

    // update student by id
    public StudentResponseDTO updateStudent (Long id, StudentRequestDTO updatedStudent){
        Student existing = findEntityById(id);

        existing.setName(updatedStudent.getName());
        existing.setCourse(updatedStudent.getCourse());
        existing.setGrade(updatedStudent.getGrade());

        return toDTO(studentRepository.save(existing));
    }

    // delete student by id
    public void deleteStudent(Long id){
        Student existing = findEntityById(id);
        studentRepository.deleteById(existing.getId());
    }

    //get all student by id
    public List<StudentResponseDTO> getAllStudent(){
        return studentRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

}
