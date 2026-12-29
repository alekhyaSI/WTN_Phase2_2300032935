package com.banking.customerservice;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/api/customers") public class CustomerServiceController {
 @GetMapping public Map<String,Object> list() { return Map.of("message","customer-service API is online","items",List.of()); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> create(@RequestBody Map<String,Object> body) { Map<String,Object> result=new LinkedHashMap<>(); result.put("message","Request accepted by customer-service; persistence/business workflow is the next implementation milestone"); result.put("received",body); return result; }
}
