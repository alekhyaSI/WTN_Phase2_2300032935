package com.banking.fundtransferservice;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/api/transfers") public class FundTransferServiceController {
 @GetMapping public Map<String,Object> list() { return Map.of("message","fund-transfer-service API is online","items",List.of()); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> create(@RequestBody Map<String,Object> body) { Map<String,Object> result=new LinkedHashMap<>(); result.put("message","Request accepted by fund-transfer-service; persistence/business workflow is the next implementation milestone"); result.put("received",body); return result; }
}
