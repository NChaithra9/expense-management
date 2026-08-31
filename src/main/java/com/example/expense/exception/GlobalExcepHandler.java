package com.example.expense.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.Map;
@RestControllerAdvice
public class GlobalExcepHandler {
    @ExceptionHandler(ExpNotFound.class)
    public ResponseEntity<Map<String, Object>> handleExpNotFound(ExpNotFound ex) {
        Map<String, Object> errorResponse = Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 404,
                "error", "Not Found",
                "message", ex.getMessage()
        );
        return ResponseEntity
        .status(HttpStatus.NOT_FOUND)
        .body(errorResponse);
    }   
}
