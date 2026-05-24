package com.ex04.handler;

import com.ex04.exception.AccessDeniedException;
import com.ex04.exception.ResourceNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.ex04.model.dto.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(
            ResourceNotFoundException.class
    )
    public ResponseEntity<?> handleNotFound(
            ResourceNotFoundException ex) {

        ErrorResponse response =
                new ErrorResponse(
                        404,
                        "Not Found",
                        ex.getMessage()
                );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(
            AccessDeniedException.class
    )
    public ResponseEntity<?> handleAccessDenied(
            AccessDeniedException ex) {

        ErrorResponse response =
                new ErrorResponse(
                        403,
                        "Forbidden",
                        ex.getMessage()
                );

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(response);
    }

    @ExceptionHandler(
            ConstraintViolationException.class
    )
    public ResponseEntity<?> handleValidation(
            ConstraintViolationException ex) {

        ErrorResponse response =
                new ErrorResponse(
                        400,
                        "Bad Request",
                        ex.getMessage()
                );

        return ResponseEntity
                .badRequest()
                .body(response);
    }
}
