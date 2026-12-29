package com.wtn.marksservice.events;
import org.springframework.kafka.annotation.KafkaListener;import org.springframework.stereotype.Component;
@Component public class StudentEventConsumer {
 @KafkaListener(topics="student-events",groupId="marks-service")
 public void receive(String event){System.out.println("Received student registration event: "+event);}
}
