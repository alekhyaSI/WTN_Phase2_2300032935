package com.wtn.studentservice.controller;
import com.wtn.studentservice.events.StudentEventProducer;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/events") public class StudentEventController{
 private final StudentEventProducer producer;public StudentEventController(StudentEventProducer p){producer=p;}
 @PostMapping("/student-registered") public Map<String,String> publish(@RequestBody Map<String,Object> student){producer.publish(student);return Map.of("status","published","topic","student-events");}
}
