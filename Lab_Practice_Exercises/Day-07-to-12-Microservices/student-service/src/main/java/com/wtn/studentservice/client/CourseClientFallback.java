package com.wtn.studentservice.client;
import org.springframework.stereotype.Component;import java.util.*;
@Component public class CourseClientFallback implements CourseClient{
 public List<Map<String,Object>> getCourses(){return List.of(Map.of("message","Course service unavailable – fallback response"));}
}
