package com.cinema.web;

import com.cinema.service.BookingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * Turns thrown {@link BookingException}s into a clean JSON error with a 400 status,
 * so the frontend can show the message. OOP concept: <b>centralised error handling</b>
 * (one place instead of try/catch in every controller &mdash; Single Responsibility).
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(BookingException.class)
    public ResponseEntity<Map<String, String>> handleBooking(BookingException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }
}
