package com.banking.fundtransferservice;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController public class HealthController { @GetMapping("/api/health") public Map<String,String> health() { return Map.of("service","fund-transfer-service","status","UP"); } }
