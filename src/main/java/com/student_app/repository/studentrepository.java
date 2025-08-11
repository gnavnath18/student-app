package com.student_app.repository;

import com.student_app.model.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface studentrepository extends JpaRepository<student, Integer> {
    
    // Custom query methods
    List<student> findByCourse(String course);
    
    List<student> findByMarksGreaterThan(int marks);
    
    List<student> findByAgeBetween(int minAge, int maxAge);
    
    List<student> findByNameContainingIgnoreCase(String name);
    
    // Custom JPQL query
    @Query("SELECT s FROM student s WHERE s.marks >= :minMarks AND s.marks <= :maxMarks")
    List<student> findStudentsByMarksRange(@Param("minMarks") int minMarks, @Param("maxMarks") int maxMarks);
    
    // Custom native query
    @Query(value = "SELECT * FROM students WHERE course = :course ORDER BY marks DESC", nativeQuery = true)
    List<student> findStudentsByCourseOrderByMarksDesc(@Param("course") String course);
    
    // Count queries
    long countByCourse(String course);
    
    @Query("SELECT COUNT(s) FROM student s WHERE s.marks >= :threshold")
    long countStudentsWithMarksAbove(@Param("threshold") int threshold);
}
