package com.wtn.studentservice.controller;
import com.wtn.studentservice.client.CourseClient;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/student-course-proxy")
public class CourseProxyController{private final CourseClient client;public CourseProxyController(CourseClient c){client=c;}@GetMapping public List<Map<String,Object>> courses(){return client.getCourses();}}
