package com.banking.transactionservice;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/api/transactions") public class TransactionServiceController {
 @GetMapping public Map<String,Object> list() { return Map.of("message","transaction-service API is online","items",List.of()); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> create(@RequestBody Map<String,Object> body) { Map<String,Object> result=new LinkedHashMap<>(); result.put("message","Request accepted by transaction-service; persistence/business workflow is the next implementation milestone"); result.put("received",body); return result; }
}
