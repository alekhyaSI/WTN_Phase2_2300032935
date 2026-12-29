package com.wtn.student.entity;
import jakarta.persistence.*; import java.util.*; import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String title;
 @JsonIgnore @ManyToMany(mappedBy="courses") private Set<Student> students=new HashSet<>();
 public Course(){} public Course(String title){this.title=title;}
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String t){title=t;}
}
