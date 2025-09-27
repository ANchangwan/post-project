package com.example.post_project.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;


@RestControllerAdvice
public class ApiExceptionHandler {

    // exception handler method
    @ExceptionHandler(value = Exception.class) 
    public ResponseEntity<ErrorResponse> handleException(HttpServletRequest req, Exception ex) {

        System.out.println("uri : " + req.getRequestURI() + 
                           ", method : " + req.getMethod() + 
                           ", ex : " + ex.getMessage());

        ErrorResponse response = ErrorResponse.builder()
                                    .code(HttpStatus.INTERNAL_SERVER_ERROR.toString())
                                    .message(ex.getMessage())
                                    .build();

        return ResponseEntity.ok().body(response);    
    }


    // exception handler method
    @ExceptionHandler(value = ArticleNotFoundException.class) 
    public ResponseEntity<ErrorResponse> handleException(HttpServletRequest req, ArticleNotFoundException ex) {

        System.out.println("uri : " + req.getRequestURI() + 
                           ", method : " + req.getMethod() + 
                           ", ex : " + ex.getMessage());


        ErrorResponse response = ErrorResponse.builder()
                                    .code(String.valueOf(HttpStatus.BAD_REQUEST.value()))
                                    .message(ex.getMessage())
                                    .build();

        return ResponseEntity.ok().body(response);    
    }
        
}
