package com.wtn.student.service;
import com.wtn.student.entity.Student; import com.wtn.student.repository.StudentRepository; import com.wtn.student.exception.*; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import java.util.*;
@Service
public class StudentService {
 private final StudentRepository repo;
 public StudentService(StudentRepository repo){this.repo=repo;}
 public List<Student> findAll(){return repo.findAll();}
 public Student findById(Long id){return repo.findById(id).orElseThrow(()->new StudentNotFoundException(id));}
 public Student create(Student s){if(s.getMarks()<0||s.getMarks()>100)throw new InvalidMarksException(); if(repo.existsByEmail(s.getEmail()))throw new DuplicateStudentException(s.getEmail()); return repo.save(s);}
 public Student update(Long id,Student s){Student old=findById(id); old.setStudentName(s.getStudentName());old.setDepartment(s.getDepartment());old.setEmail(s.getEmail());old.setMarks(s.getMarks());if(s.getAddress()!=null)old.setAddress(s.getAddress());return repo.save(old);}
 public void delete(Long id){if(!repo.existsById(id))throw new StudentNotFoundException(id);repo.deleteById(id);}
 public Page<Student> page(int page,int size,String sortBy,String direction){Sort sort=direction.equalsIgnoreCase("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();return repo.findAll(PageRequest.of(page,size,sort));}
 public List<Student> byDepartment(String d){return repo.findByDepartment(d);}
 public List<Student> byName(String n){return repo.findByStudentNameContainingIgnoreCase(n);}
 public List<Student> marksAbove(int m){return repo.findByMarksGreaterThan(m);}
 public List<Student> jpql(String d,int m){return repo.findDepartmentStudentsWithMinimumMarks(d,m);}
}
