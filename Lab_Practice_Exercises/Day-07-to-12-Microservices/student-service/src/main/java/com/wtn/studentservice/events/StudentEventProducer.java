package com.wtn.studentservice.events;
import org.springframework.kafka.core.KafkaTemplate;import org.springframework.stereotype.Component;import java.util.Map;
@Component public class StudentEventProducer {
 private final KafkaTemplate<String,Object> kafka;
 public StudentEventProducer(KafkaTemplate<String,Object> kafka){this.kafka=kafka;}
 public void publish(Object student){kafka.send("student-events",student);}
}
