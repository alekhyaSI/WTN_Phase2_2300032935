package com.wtn.student.controller;
import com.wtn.student.entity.Student; import com.wtn.student.service.StudentService; import jakarta.validation.Valid;
import org.springframework.data.domain.Page; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import io.swagger.v3.oas.annotations.Operation; import java.util.*;
@RestController @RequestMapping("/students") @CrossOrigin(origins="*")
public class StudentController {
 private final StudentService service; public StudentController(StudentService s){service=s;}
 @GetMapping @Operation(summary="List all students") public List<Student> all(){return service.findAll();}
 @GetMapping("/{id}") @Operation(summary="Get student by ID") public Student one(@PathVariable Long id){return service.findById(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) @Operation(summary="Register a student") public Student create(@Valid @RequestBody Student s){return service.create(s);}
 @PutMapping("/{id}") @Operation(summary="Update a student") public Student update(@PathVariable Long id,@Valid @RequestBody Student s){return service.update(id,s);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @Operation(summary="Delete a student") public void delete(@PathVariable Long id){service.delete(id);}
 @GetMapping("/page") public Page<Student> page(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="5") int size,@RequestParam(defaultValue="studentName") String sortBy,@RequestParam(defaultValue="asc") String direction){return service.page(page,size,sortBy,direction);}
 @GetMapping("/department/{department}") public List<Student> department(@PathVariable String department){return service.byDepartment(department);}
 @GetMapping("/search") public List<Student> search(@RequestParam String name){return service.byName(name);}
 @GetMapping("/marks-above/{marks}") public List<Student> marks(@PathVariable int marks){return service.marksAbove(marks);}
 @GetMapping("/query") public List<Student> query(@RequestParam String department,@RequestParam(defaultValue="0") int minimumMarks){return service.jpql(department,minimumMarks);}
}
