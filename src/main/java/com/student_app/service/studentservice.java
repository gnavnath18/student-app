package com.student_app.service;

import com.student_app.model.student;
import com.student_app.repository.studentrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentservice {

    @Autowired
    private studentrepository studentRepo;

    // Get all students
    public List<student> getAllStudents() {
        return studentRepo.findAll();
    }

    // Get student by ID
    public Optional<student> getStudentById(int id) {
        return studentRepo.findById(id);
    }

    // Create new student
    public student createStudent(student student) {
        // Business logic validation
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        if (student.getAge() < 1 || student.getAge() > 120) {
            throw new IllegalArgumentException("Student age must be between 1 and 120");
        }
        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new IllegalArgumentException("Student marks must be between 0 and 100");
        }
        if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Student course cannot be empty");
        }
        
        return studentRepo.save(student);
    }

    // Update student
    public student updateStudent(int id, student updatedStudent) {
        Optional<student> existingStudent = studentRepo.findById(id);
        
        if (existingStudent.isPresent()) {
            student student = existingStudent.get();
            
            // Update fields if provided
            if (updatedStudent.getName() != null && !updatedStudent.getName().trim().isEmpty()) {
                student.setName(updatedStudent.getName());
            }
            if (updatedStudent.getAge() > 0 && updatedStudent.getAge() <= 120) {
                student.setAge(updatedStudent.getAge());
            }
            if (updatedStudent.getCourse() != null && !updatedStudent.getCourse().trim().isEmpty()) {
                student.setCourse(updatedStudent.getCourse());
            }
            if (updatedStudent.getMarks() >= 0 && updatedStudent.getMarks() <= 100) {
                student.setMarks(updatedStudent.getMarks());
            }
            
            return studentRepo.save(student);
        } else {
            throw new IllegalArgumentException("Student with ID " + id + " not found");
        }
    }

    // Delete student
    public void deleteStudent(int id) {
        if (!studentRepo.existsById(id)) {
            throw new IllegalArgumentException("Student with ID " + id + " not found");
        }
        studentRepo.deleteById(id);
    }

    // Get students by course
    public List<student> getStudentsByCourse(String course) {
        return studentRepo.findByCourse(course);
    }

    // Get students with marks above threshold
    public List<student> getStudentsWithMarksAbove(int threshold) {
        return studentRepo.findByMarksGreaterThan(threshold);
    }

    // Get average marks by course
    public double getAverageMarksByCourse(String course) {
        List<student> students = studentRepo.findByCourse(course);
        if (students.isEmpty()) {
            return 0.0;
        }
        
        double totalMarks = students.stream()
                .mapToInt(student::getMarks)
                .sum();
        
        return totalMarks / students.size();
    }
}
