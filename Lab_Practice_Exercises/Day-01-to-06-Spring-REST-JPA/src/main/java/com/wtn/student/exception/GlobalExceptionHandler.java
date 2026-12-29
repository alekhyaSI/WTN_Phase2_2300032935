package com.wtn.student.exception;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.web.bind.MethodArgumentNotValidException; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(StudentNotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,String> notFound(RuntimeException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler({DuplicateStudentException.class,InvalidMarksException.class}) @ResponseStatus(HttpStatus.CONFLICT)
 public Map<String,String> conflict(RuntimeException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,Object> validation(MethodArgumentNotValidException e){
  Map<String,String> errors=new LinkedHashMap<>(); e.getBindingResult().getFieldErrors().forEach(x->errors.put(x.getField(),x.getDefaultMessage()));
  return Map.of("error","Validation failed","fields",errors);
 }
}
