package com.wtn.courseservice.controller;
import com.wtn.courseservice.entity.Course;import com.wtn.courseservice.repository.CourseRepository;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/courses")
public class CourseController{
 private final CourseRepository repo; public CourseController(CourseRepository r){repo=r;}
 @GetMapping public List<Course> all(){return repo.findAll();}
 @GetMapping("/{id}") public Course one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
 @PostMapping public Course create(@RequestBody Course value){return repo.save(value);}
 @PutMapping("/{id}") public Course update(@PathVariable Long id,@RequestBody Course value){value.setCourseId(id);return repo.save(value);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
