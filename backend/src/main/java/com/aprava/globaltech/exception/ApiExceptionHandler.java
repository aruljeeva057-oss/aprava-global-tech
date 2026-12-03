package com.aprava.globaltech.exception;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<?> validation(MethodArgumentNotValidException ex){Map<String,String> errors=new LinkedHashMap<>();ex.getBindingResult().getFieldErrors().forEach(e->errors.putIfAbsent(e.getField(),e.getDefaultMessage()));return ResponseEntity.badRequest().body(Map.of("error","Validation failed.","details",errors));}
 @ExceptionHandler(NoSuchElementException.class)
 public ResponseEntity<?> notFound(NoSuchElementException ex){return ResponseEntity.status(404).body(Map.of("error",ex.getMessage()));}
 @ExceptionHandler(Exception.class)
 public ResponseEntity<?> general(Exception ex){return ResponseEntity.status(500).body(Map.of("error","An unexpected server error occurred."));}
}
