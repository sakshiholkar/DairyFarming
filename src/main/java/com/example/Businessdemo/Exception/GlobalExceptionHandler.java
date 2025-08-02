package com.example.Businessdemo.Exception;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice//this enables global exception handling

 public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleCustomerNotFoundException(CustomerNotFoundException ex) {
       logger.warn("Customer Not Found :{}",ex.getMessage());
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", ex.getMessage());
        body.put("status", HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);
    }
     @ExceptionHandler(FarmerNotFoundException.class)
     public ResponseEntity<Map<String,Object>> handleFarmerNotFound(FarmerNotFoundException fx) {
         logger.warn("Farmer Not Found :{}", fx.getMessage());
         Map<String, Object> body = new HashMap<>();
         body.put("timestamp", LocalDateTime.now());
         body.put("message", fx.getMessage());
         body.put("status", HttpStatus.NOT_FOUND.value());
         return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);
     }
     @ExceptionHandler(OwnerNotFoundException.class)
     public ResponseEntity<ErrorDetails> handleOwnerNotFoundException(OwnerNotFoundException ox, WebRequest request)
     {
        ErrorDetails e1=new ErrorDetails(LocalDateTime.now(), ox.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(e1,HttpStatus.NOT_FOUND);

     }

    @ExceptionHandler(Exception.class)
    public  ResponseEntity<Map<String,Object>> handlerGeneralException(Exception ex) {
         logger.error("Unexpected error: {}", ex.getMessage(), ex);
         Map<String, Object> body = new HashMap<>();
         body.put("timestamp", LocalDateTime.now());
         body.put("message", "unexpected error" + ex.getMessage());
         body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
         return null;
     }
}
