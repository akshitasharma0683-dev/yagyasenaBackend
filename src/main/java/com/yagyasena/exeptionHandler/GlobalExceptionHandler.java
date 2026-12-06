package com.yagyasena.exeptionHandler;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.yagyasena.DTO.JourneyResponseDTO;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDto> handleRuntimeException(RuntimeException ex,
            HttpServletRequest request) {

        ExceptionResponseDto exceptionResponseObj = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "Internal Server Error",
                request.getRequestURI()

        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionResponseObj);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> handleUserNotFound(UserNotFoundException ex,
            HttpServletRequest request) {

        ExceptionResponseDto responseObj = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                "User Not Found",
                request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseObj);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionDto> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> fieldErrors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }

        ValidationExceptionDto responseObj = new ValidationExceptionDto(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Validation failed",
                request.getRequestURI(),
                fieldErrors

        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseObj);
    }

    @ExceptionHandler(ContactNotFoundException.class)
    public ResponseEntity<ExceptionResponseDto> handleContactNotFound(ContactNotFoundException ex,
            HttpServletRequest request) {

        ExceptionResponseDto responseObj = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                "Contact Not Found",
                request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseObj);
    }

    @ExceptionHandler(JourneyAlreadyActiveException.class)
    public ResponseEntity<ExceptionResponseDto> handlerJourneyAlreadyActiveException(JourneyAlreadyActiveException ex, HttpServletRequest request){
        ExceptionResponseDto responseObj = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                "Journey alrery active ",
                request.getRequestURI());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(responseObj);
    }

    @ExceptionHandler(JourneyNotfoundException.class)
    public ResponseEntity<ExceptionResponseDto> handlerJourneyNotfoundException(
            JourneyNotfoundException ex,
            HttpServletRequest request) {
        ExceptionResponseDto responseObj = new ExceptionResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                "Journey not exist ",
                request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseObj);
    }

    @ExceptionHandler(AccessDeniedException.class)
public ResponseEntity<ExceptionResponseDto> handleAccessDenied(
        AccessDeniedException ex, HttpServletRequest request) {
                ExceptionResponseDto responseObj = new ExceptionResponseDto(
                        LocalDateTime.now(),
                        HttpStatus.FORBIDDEN.value(),
                        HttpStatus.FORBIDDEN.getReasonPhrase(),
                        "Journey not exist ",
                        request.getRequestURI());

    return ResponseEntity.status(HttpStatus.FORBIDDEN)
            .body(responseObj);
}

 @ExceptionHandler(JourneyNotActiveException.class)
public ResponseEntity<ExceptionResponseDto> handleJourneyNotActiveException(
                JourneyNotActiveException ex, HttpServletRequest request) {
                ExceptionResponseDto responseObj = new ExceptionResponseDto(
                        LocalDateTime.now(),
                        HttpStatus.CONFLICT.value(),
                        HttpStatus.CONFLICT.getReasonPhrase(),
                        "Journey is already active ",
                        request.getRequestURI());

    return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(responseObj);
}

}
