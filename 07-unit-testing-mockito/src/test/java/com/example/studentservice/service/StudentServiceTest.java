package com.example.studentservice.service;

import com.example.studentservice.dto.StudentRequestDTO;
import com.example.studentservice.dto.StudentResponseDTO;
import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllStudent(){
        // ARRANGE — set up fake data and tell the mock what to return

        Student student1 = new Student("Aizel Joy", "Computer Science", 1.5);
        Student student2 = new Student("John Carlo", "Computer Science", 1.25);
        List<Student> fakeStudent = Arrays.asList(student1,student2);

        when(studentRepository.findAll()).thenReturn(fakeStudent);

        // ACT — call the method we're testing
        List<StudentResponseDTO> result = studentService.getAllStudent();

        // ASSERT — verify the result is what we expect
        assertEquals(2, result.size());
        assertEquals("Aizel Joy", result.get(0).getName());
        assertEquals("John Carlo", result.get(1).getName());

        // VERIFY — confirm the repository was actually called
        verify(studentRepository, times(1)).findAll();
    }

    // Test: getStudentById — Student Found
    @Test
    void testGetStudentById_Found(){
        // Arrange
        Student student = new Student("Aizel Joy", "Computer Science", 1.5);
        student.setId(1L);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        // Act
        StudentResponseDTO result = studentService.getStudentById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Aizel Joy", result.getName());
        assertEquals(1L, result.getId());

        verify(studentRepository, times(1)).findById(1L);
    }

    // Test: getStudentById — Student NOT Found
    @Test
    void testGetStudentById_NotFound(){
        // Arrange — return empty Optional (student doesn't exist)
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert — expect RuntimeException
        RuntimeException exception = assertThrows(RuntimeException.class, ()->
            studentService.getStudentById(99L));

        assertEquals("Student not found with id 99", exception.getMessage());
        verify(studentRepository, times(1)).findById(99L);
    }

    // Test: createStudent
    @Test
    void testCreateStudent(){
        // Arrange

        StudentRequestDTO request = new StudentRequestDTO(
                "Michaela Joy",
                "Information System",
                2.0
        );

        Student savedStudent = new Student(
                "Michaela Joy",
                "Information System",
                2.0
        );
        savedStudent.setId(1L);

        when(studentRepository.save(any(Student.class))).thenReturn(savedStudent);


        // Act
        StudentResponseDTO result = studentService.createStudent(request);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Michaela Joy", result.getName());
        assertEquals("Information System", result.getCourse());
        assertEquals(2.0, result.getGrade());

        verify(studentRepository, times(1)).save(any(Student.class));
    }

    // Test: updateStudent
    @Test
    void testUpdateStudent(){
        // Arrange — existing student in database
        Student existing = new Student("Aizel Joy", "Computer Science", 1.5);
        existing.setId(1L);

        // Updated data from the client
        StudentRequestDTO updateData = new StudentRequestDTO("Aizel Joy", "Information Technology", 1.5);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(studentRepository.save(existing)).thenReturn(existing);

        // Act
        StudentResponseDTO result = studentService.updateStudent(1L, updateData);

        // Assert
        assertEquals("Information Technology", result.getCourse());
        assertEquals(1.5, result.getGrade());

        verify(studentRepository, times(1)).findById(1L);
        verify(studentRepository, times(1)).save(existing);
    }

    // Test: deleteStudent
    @Test
    void testDeleteStudent(){
        // Arrange
        Student student = new Student("Aizel Joy", "Computer Science",1.5);
        student.setId(1L);

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        doNothing().when(studentRepository).deleteById(1L);

        // Act
        studentService.deleteStudent(1L);

        // Assert — verify both findById and deleteById were called
        verify(studentRepository, times(1)).findById(1L);
        verify(studentRepository, times(1)).deleteById(1L);
    }
}
