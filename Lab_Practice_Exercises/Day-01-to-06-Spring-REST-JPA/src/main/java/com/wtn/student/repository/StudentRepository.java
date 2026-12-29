package com.wtn.student.repository;
import com.wtn.student.entity.Student; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.*;
public interface StudentRepository extends JpaRepository<Student,Long> {
 boolean existsByEmail(String email);
 List<Student> findByDepartment(String department);
 List<Student> findByStudentNameContainingIgnoreCase(String studentName);
 List<Student> findByMarksGreaterThan(int marks);
 @Query("select s from Student s where lower(s.department)=lower(:department) and s.marks >= :minimum")
 List<Student> findDepartmentStudentsWithMinimumMarks(@Param("department") String department,@Param("minimum") int minimum);
}
