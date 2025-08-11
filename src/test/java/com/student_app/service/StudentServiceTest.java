package com.student_app.service;

import com.student_app.model.student;
import com.student_app.repository.studentrepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private studentrepository studentRepo;

    @InjectMocks
    private studentservice studentService;

    private student testStudent;

    @BeforeEach
    void setUp() {
        testStudent = new student("John Doe", 20, "Computer Science", 85);
        testStudent.setId(1);
    }

    @Test
    void getAllStudents_ShouldReturnAllStudents() {
        // Arrange
        List<student> expectedStudents = Arrays.asList(testStudent);
        when(studentRepo.findAll()).thenReturn(expectedStudents);

        // Act
        List<student> actualStudents = studentService.getAllStudents();

        // Assert
        assertEquals(expectedStudents, actualStudents);
        verify(studentRepo, times(1)).findAll();
    }

    @Test
    void getStudentById_WhenStudentExists_ShouldReturnStudent() {
        // Arrange
        when(studentRepo.findById(1)).thenReturn(Optional.of(testStudent));

        // Act
        Optional<student> actualStudent = studentService.getStudentById(1);

        // Assert
        assertTrue(actualStudent.isPresent());
        assertEquals(testStudent, actualStudent.get());
        verify(studentRepo, times(1)).findById(1);
    }

    @Test
    void getStudentById_WhenStudentDoesNotExist_ShouldReturnEmpty() {
        // Arrange
        when(studentRepo.findById(999)).thenReturn(Optional.empty());

        // Act
        Optional<student> actualStudent = studentService.getStudentById(999);

        // Assert
        assertFalse(actualStudent.isPresent());
        verify(studentRepo, times(1)).findById(999);
    }

    @Test
    void createStudent_WithValidData_ShouldReturnCreatedStudent() {
        // Arrange
        student newStudent = new student("Jane Smith", 22, "Mathematics", 90);
        when(studentRepo.save(any(student.class))).thenReturn(newStudent);

        // Act
        student createdStudent = studentService.createStudent(newStudent);

        // Assert
        assertEquals(newStudent, createdStudent);
        verify(studentRepo, times(1)).save(newStudent);
    }

    @Test
    void createStudent_WithEmptyName_ShouldThrowException() {
        // Arrange
        student invalidStudent = new student("", 20, "Computer Science", 85);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> studentService.createStudent(invalidStudent));
        assertEquals("Student name cannot be empty", exception.getMessage());
        verify(studentRepo, never()).save(any());
    }

    @Test
    void createStudent_WithInvalidAge_ShouldThrowException() {
        // Arrange
        student invalidStudent = new student("John Doe", 150, "Computer Science", 85);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> studentService.createStudent(invalidStudent));
        assertEquals("Student age must be between 1 and 120", exception.getMessage());
        verify(studentRepo, never()).save(any());
    }

    @Test
    void createStudent_WithInvalidMarks_ShouldThrowException() {
        // Arrange
        student invalidStudent = new student("John Doe", 20, "Computer Science", 150);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> studentService.createStudent(invalidStudent));
        assertEquals("Student marks must be between 0 and 100", exception.getMessage());
        verify(studentRepo, never()).save(any());
    }

    @Test
    void updateStudent_WhenStudentExists_ShouldReturnUpdatedStudent() {
        // Arrange
        student existingStudent = new student("John Doe", 20, "Computer Science", 85);
        existingStudent.setId(1);
        
        student updateData = new student();
        updateData.setName("John Updated");
        updateData.setMarks(95);

        when(studentRepo.findById(1)).thenReturn(Optional.of(existingStudent));
        when(studentRepo.save(any(student.class))).thenReturn(existingStudent);

        // Act
        student updatedStudent = studentService.updateStudent(1, updateData);

        // Assert
        assertEquals("John Updated", updatedStudent.getName());
        assertEquals(95, updatedStudent.getMarks());
        verify(studentRepo, times(1)).findById(1);
        verify(studentRepo, times(1)).save(existingStudent);
    }

    @Test
    void updateStudent_WhenStudentDoesNotExist_ShouldThrowException() {
        // Arrange
        student updateData = new student();
        updateData.setName("John Updated");

        when(studentRepo.findById(999)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> studentService.updateStudent(999, updateData));
        assertEquals("Student with ID 999 not found", exception.getMessage());
        verify(studentRepo, times(1)).findById(999);
        verify(studentRepo, never()).save(any());
    }

    @Test
    void deleteStudent_WhenStudentExists_ShouldDeleteSuccessfully() {
        // Arrange
        when(studentRepo.existsById(1)).thenReturn(true);
        doNothing().when(studentRepo).deleteById(1);

        // Act
        studentService.deleteStudent(1);

        // Assert
        verify(studentRepo, times(1)).existsById(1);
        verify(studentRepo, times(1)).deleteById(1);
    }

    @Test
    void deleteStudent_WhenStudentDoesNotExist_ShouldThrowException() {
        // Arrange
        when(studentRepo.existsById(999)).thenReturn(false);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> studentService.deleteStudent(999));
        assertEquals("Student with ID 999 not found", exception.getMessage());
        verify(studentRepo, times(1)).existsById(999);
        verify(studentRepo, never()).deleteById(any());
    }
}
