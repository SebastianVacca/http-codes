package com.devsenior.svacca.httpcodes.config;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.devsenior.svacca.httpcodes.dto.ApiErrorResponse;
import com.devsenior.svacca.httpcodes.exception.AlreadyExistException;
import com.devsenior.svacca.httpcodes.exception.EmailAlreadyExistException;
import com.devsenior.svacca.httpcodes.exception.MissingValuesException;
import com.devsenior.svacca.httpcodes.exception.UserNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse<List<String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception, HttpServletRequest request){
        var messages = exception.getAllErrors().stream()
            .map(e -> e.getDefaultMessage())
            .toList();
        return ResponseEntity.internalServerError()
            .body(new ApiErrorResponse<List<String>>(
                LocalDateTime.now(), 
                HttpStatus.BAD_REQUEST, 
                messages,
                request.getRequestURI()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse<String>> handleException(Exception exception, HttpServletRequest request){
        return ResponseEntity.internalServerError()
            .body(new ApiErrorResponse<String>(
                LocalDateTime.now(), 
                HttpStatus.BAD_REQUEST, 
                exception.getMessage(),
                request.getRequestURI()));
    }
    
    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleEmailAlreadyExistException(EmailAlreadyExistException exception, HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new ApiErrorResponse<String>(
                LocalDateTime.now(), 
                HttpStatus.BAD_REQUEST, 
                "El correo electrónico ya se encuentra registrado",
                request.getRequestURI()));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleUserNotFoundException(UserNotFoundException exception, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(new ApiErrorResponse<String>(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND, 
            exception.getMessage(),
            request.getRequestURI()));
    }

    @ExceptionHandler(MissingValuesException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleMissingValuesRexception(MissingValuesException exception, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(new ApiErrorResponse<String>(
            LocalDateTime.now(), 
            HttpStatus.BAD_REQUEST, 
            exception.getMessage(), 
            request.getRequestURI()));
    }

    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<ApiErrorResponse<String>> handleAlreadyExistException(AlreadyExistException exception, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(new ApiErrorResponse<String>(
            LocalDateTime.now(), 
            HttpStatus.CONFLICT, 
            exception.getMessage(), 
            request.getRequestURI()));
    }
}
