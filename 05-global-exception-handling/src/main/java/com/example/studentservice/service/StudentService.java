package com.example.studentservice.service;

import com.example.studentservice.dto.StudentRequestDTO;
import com.example.studentservice.dto.StudentResponseDTO;
import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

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

    //GET all student
    public List<StudentResponseDTO> getAllStudent(){
        logger.info("Fetching all students");
        List<StudentResponseDTO> students = studentRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
        logger.info("Found {} students", students.size());
        return students;
    }

    // GET one student by id // used in controller
    public StudentResponseDTO getStudentById (Long id){
        logger.info("Fetching student with id: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Student not found with id {}", id);
                    return new RuntimeException("Student not found with id " + id);
                });
        return toDTO(student);
    }

    // get student by id // use for this service
    private Student findEntityById (Long id){
        return studentRepository.findById(id)
                . orElseThrow(()-> new RuntimeException("Student not found with id: " + id));
    }

    // POST - create new student
    public StudentResponseDTO createStudent (StudentRequestDTO dto){
        logger.info("Creating student: name={}, course={}, grade={}",
                dto.getName(), dto.getCourse(), dto.getGrade()
        );

        Student student = new Student(
                dto.getName(),
                dto.getCourse(),
                dto.getGrade()
        );

        Student saved = studentRepository.save(student);
        logger.info("Student created with id: {}",  saved.getId());

        return toDTO(saved);
    }

    // PUT - update existing student
    public StudentResponseDTO updateStudent (Long id, StudentRequestDTO updatedStudent){
        logger.info("Updating student with id: {}", id);
        Student existing = findEntityById(id);

        existing.setName(updatedStudent.getName());
        existing.setCourse(updatedStudent.getCourse());
        existing.setGrade(updatedStudent.getGrade());

        Student saved = studentRepository.save(existing);
        logger.info("Student updated: id: {}", id);
        return toDTO(saved);
    }

    // DELETE student by id
    public void deleteStudent(Long id){
        logger.info("Deleting student with id: {}", id);
        Student existing = findEntityById(id);
        studentRepository.deleteById(existing.getId());
        logger.info("Student deleted: id: {}", id);
    }

    // Find by name
    public List<StudentResponseDTO> getStudentByName(String name){
        logger.info("Searching students by name {}", name);
        List<StudentResponseDTO> student = studentRepository.findByName(name)
                .stream()
                .map(this::toDTO)
                .toList();
        logger.info("Found student with name {}", name);
        return student;
    }

    // Find by course
    public List<StudentResponseDTO> getStudentByCourse(String course){
        logger.info("Searching student by course {}", course);
        List<StudentResponseDTO> student = studentRepository.findByCourse(course)
                .stream()
                .map(this::toDTO)
                .toList();
        logger.info("Found student with course {}", course);
        return student;
    }

    // Find by name containing keyword
    public List<StudentResponseDTO> getStudentByNameContaining(String keyword){
        logger.info("Searching students with name containing: {}", keyword);
        List<StudentResponseDTO> student = studentRepository.findByNameContaining(keyword)
                .stream()
                .map(this::toDTO)
                .toList();
        logger.info("Found students with name containing: {}", keyword);
        return student;
    }

    // Find students with grade above a value
    public List<StudentResponseDTO> findStudentWithGradeGreaterThan(Double grade){
        logger.info("Searching students with grade greater than: {}", grade);
        List<StudentResponseDTO> student = studentRepository.findByGradeGreaterThan(grade)
                .stream()
                .map(this::toDTO)
                .toList();
        logger.info("Found student with grade greater than: {}", grade);
        return student;
    }

    // Count students in a course
    public long countStudentByCourse(String course){
        logger.info("Counting students in course: {}", course);
        long count = studentRepository.countByCourse(course);
        logger.info("Found {} student in course: {}", count, course);
        return count;
    }
}
