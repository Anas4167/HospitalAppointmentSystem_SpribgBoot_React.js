package com.example.HospitalAppointmentSystem.exception;

import com.example.HospitalAppointmentSystem.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    // 404 - Resource Not Found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI()
        );
    }



    // 409 - Duplicate Resource
    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateResource(
            DuplicateResourceException ex,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request.getRequestURI()
        );
    }



    // 400 - Bad Request
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(
            BadRequestException ex,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request.getRequestURI()
        );
    }



    // 400 - IllegalArgumentException
    // Used by PatientService, DoctorService, etc.
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(
            IllegalArgumentException ex,
            HttpServletRequest request) {

        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request.getRequestURI()
        );
    }



    // 400 - Validation Errors (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {


        Map<String, String> errors = new LinkedHashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            errors.put(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }


        Map<String, Object> response = new LinkedHashMap<>();

        response.put("timestamp", LocalDateTime.now());
        response.put("status", 400);
        response.put("error", "Validation Error");

        response.put(
                "message",
                errors.values().iterator().next()
        );

        response.put("errors", errors);
        response.put("path", request.getRequestURI());


        return ResponseEntity
                .badRequest()
                .body(response);
    }



    // Wrong JSON format (dateOfBirth, invalid JSON)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleJsonParseError(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        Map<String,Object> response = new LinkedHashMap<>();

        response.put("timestamp", LocalDateTime.now());
        response.put("status", 400);
        response.put("error", "Invalid Request");


        String message = ex.getMessage();


        if (message.contains("availableDate")) {

            response.put(
                    "message",
                    "availableDate format is incorrect. Use yyyy-MM-dd"
            );


        } else if (message.contains("appointmentDate")) {

            response.put(
                    "message",
                    "appointmentDate format is incorrect. Use dd/MM/yyyy HH:mm"
            );


        } else if (message.contains("LocalTime")) {

            response.put(
                    "message",
                    "Time format is incorrect. Use HH:mm:ss"
            );


        } else if (message.contains("LocalDateTime")) {

            response.put(
                    "message",
                    "Date and time format is incorrect. Use yyyy-MM-dd HH:mm"
            );


        } else {

            response.put(
                    "message",
                    "Invalid JSON format."
            );
        }


        response.put("path", request.getRequestURI());


        return ResponseEntity
                .badRequest()
                .body(response);
    }
    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ApiResponse<String>> handleAccessDenied(
            AuthorizationDeniedException ex) {

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new ApiResponse<>(
                        "You do not have permission to access this resource.",
                        null
                ));
    }


    // 500 - Unexpected Error
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGlobalException(
            Exception ex,
            HttpServletRequest request) {


        ex.printStackTrace();


        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Something went wrong. Please try again later.",
                request.getRequestURI()
        );
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,Object>> handleDatabaseError(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {


        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Cannot delete this patient because related records exist.",
                request.getRequestURI()
        );
    }



    // Common Response Builder
    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            HttpStatus status,
            String message,
            String path) {


        Map<String, Object> response = new LinkedHashMap<>();

        response.put("timestamp", LocalDateTime.now());
        response.put("status", status.value());
        response.put("error", status.getReasonPhrase());
        response.put("message", message);
        response.put("path", path);


        return ResponseEntity
                .status(status)
                .body(response);
    }

}