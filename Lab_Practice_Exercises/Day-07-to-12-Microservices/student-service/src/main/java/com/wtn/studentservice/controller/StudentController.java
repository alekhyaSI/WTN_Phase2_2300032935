package com.wtn.studentservice.controller;
import com.wtn.studentservice.entity.Student;import com.wtn.studentservice.repository.StudentRepository;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/students")
public class StudentController{
 private final StudentRepository repo; public StudentController(StudentRepository r){repo=r;}
 @GetMapping public List<Student> all(){return repo.findAll();}
 @GetMapping("/{id}") public Student one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
 @PostMapping public Student create(@RequestBody Student value){return repo.save(value);}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@RequestBody Student value){value.setStudentId(id);return repo.save(value);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
