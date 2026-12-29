package com.banking.transactionservice;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController public class HealthController { @GetMapping("/api/health") public Map<String,String> health() { return Map.of("service","transaction-service","status","UP"); } }
