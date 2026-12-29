package com.wtn.student.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.util.*;
@Entity @Table(name="students")
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long studentId;
 @NotBlank(message="Student name cannot be empty") private String studentName;
 @NotBlank(message="Department is required") private String department;
 @Email(message="Email must be valid") @NotBlank private String email;
 @Min(value=0,message="Marks must be between 0 and 100") @Max(value=100,message="Marks must be between 0 and 100") private int marks;
 @OneToOne(cascade=CascadeType.ALL) @JoinColumn(name="address_id") private Address address;
 @ManyToOne @JoinColumn(name="department_id") private Department departmentEntity;
 @ManyToMany @JoinTable(name="student_courses",joinColumns=@JoinColumn(name="student_id"),inverseJoinColumns=@JoinColumn(name="course_id"))
 private Set<Course> courses=new HashSet<>();
 public Student(){}
 public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
 public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public int getMarks(){return marks;} public void setMarks(int v){marks=v;}
 public Address getAddress(){return address;} public void setAddress(Address v){address=v;}
 public Department getDepartmentEntity(){return departmentEntity;} public void setDepartmentEntity(Department v){departmentEntity=v;}
 public Set<Course> getCourses(){return courses;} public void setCourses(Set<Course> v){courses=v;}
}
