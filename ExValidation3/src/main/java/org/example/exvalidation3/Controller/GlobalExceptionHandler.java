package org.example.exvalidation3.Controller;

import org.example.exvalidation3.ApiResponse.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleDateFormat(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(400)
                .body(new ApiResponse("Date must be in format yyyy-MM-dd"));
    }


}
