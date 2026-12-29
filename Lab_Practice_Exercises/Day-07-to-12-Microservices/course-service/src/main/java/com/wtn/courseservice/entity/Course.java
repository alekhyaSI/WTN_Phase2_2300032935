package com.wtn.courseservice.entity;
import jakarta.persistence.*;
@Entity public class Course{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long courseId; private String courseName; private String description; public Course(){} public Long getCourseId(){return courseId;} public void setCourseId(Long v){courseId=v;} public String getCourseName(){return courseName;} public void setCourseName(String v){courseName=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} }
