package com.wtn.marksservice.entity;
import jakarta.persistence.*;
@Entity public class Mark{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long markId; private Long studentId; private Long courseId; private double score; public Mark(){} public Long getMarkId(){return markId;} public void setMarkId(Long v){markId=v;} public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;} public Long getCourseId(){return courseId;} public void setCourseId(Long v){courseId=v;} public double getScore(){return score;} public void setScore(double v){score=v;} }
