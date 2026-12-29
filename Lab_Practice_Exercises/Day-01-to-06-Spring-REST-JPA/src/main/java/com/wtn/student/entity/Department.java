package com.wtn.student.entity;
import jakarta.persistence.*; import java.util.*; import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String name;
 @JsonIgnore @OneToMany(mappedBy="departmentEntity") private List<Student> students=new ArrayList<>();
 public Department(){} public Department(String name){this.name=name;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String n){name=n;}
 public List<Student> getStudents(){return students;}
}
