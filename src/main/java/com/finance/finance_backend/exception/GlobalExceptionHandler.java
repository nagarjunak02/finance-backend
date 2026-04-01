package com.finance.finance_backend.exception;

import com.finance.finance_backend.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    @ResponseBody
    public ApiResponse<String> handleRuntimeException(RuntimeException ex) {
        return new ApiResponse<>("error", ex.getMessage());
    }

    @ExceptionHandler(org.springframework.web.server.ResponseStatusException.class)
    @ResponseBody
    public ApiResponse<String> handleResponseStatusException(org.springframework.web.server.ResponseStatusException ex) {
        return new ApiResponse<>("error", ex.getReason());
    }
    @ExceptionHandler(jakarta.validation.ConstraintViolationException.class)
    @ResponseBody
    public ApiResponse<String> handleValidationException(jakarta.validation.ConstraintViolationException ex) {

        String message = ex.getConstraintViolations()
                .stream()
                .map(v -> v.getMessage())
                .findFirst()
                .orElse("Validation error");

        return new ApiResponse<>("error", message);
    }
}