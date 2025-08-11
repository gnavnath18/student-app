package com.student_app.controller;

import com.student_app.model.student;
import com.student_app.service.studentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")  
public class studentcontroller {

    @Autowired
    private studentservice studentService;

    // Get all students
    @GetMapping
    public ResponseEntity<List<student>> getAllStudents() {
        try {
            List<student> students = studentService.getAllStudents();
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<student> getStudentById(@PathVariable int id) {
        try {
            Optional<student> student = studentService.getStudentById(id);
            return student.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Create new student
    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody student student) {
        try {
            student createdStudent = studentService.createStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating student");
        }
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id, @RequestBody student updatedStudent) {
        try {
            student student = studentService.updateStudent(id, updatedStudent);
            return ResponseEntity.ok(student);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating student");
        }
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.ok().body("Student deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting student");
        }
    }

    // Get students by course
    @GetMapping("/course/{course}")
    public ResponseEntity<List<student>> getStudentsByCourse(@PathVariable String course) {
        try {
            List<student> students = studentService.getStudentsByCourse(course);
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Get students with marks above threshold
    @GetMapping("/marks-above/{threshold}")
    public ResponseEntity<List<student>> getStudentsWithMarksAbove(@PathVariable int threshold) {
        try {
            List<student> students = studentService.getStudentsWithMarksAbove(threshold);
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Get average marks by course
    @GetMapping("/average-marks/{course}")
    public ResponseEntity<Double> getAverageMarksByCourse(@PathVariable String course) {
        try {
            double average = studentService.getAverageMarksByCourse(course);
            return ResponseEntity.ok(average);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
