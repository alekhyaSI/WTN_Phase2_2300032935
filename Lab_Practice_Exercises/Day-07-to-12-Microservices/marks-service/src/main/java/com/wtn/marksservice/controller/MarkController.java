package com.wtn.marksservice.controller;
import com.wtn.marksservice.entity.Mark;import com.wtn.marksservice.repository.MarkRepository;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/marks")
public class MarkController{
 private final MarkRepository repo; public MarkController(MarkRepository r){repo=r;}
 @GetMapping public List<Mark> all(){return repo.findAll();}
 @GetMapping("/{id}") public Mark one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
 @PostMapping public Mark create(@RequestBody Mark value){return repo.save(value);}
 @PutMapping("/{id}") public Mark update(@PathVariable Long id,@RequestBody Mark value){value.setMarkId(id);return repo.save(value);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
