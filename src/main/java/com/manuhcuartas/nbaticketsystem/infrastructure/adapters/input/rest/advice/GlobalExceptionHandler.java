package com.manuhcuartas.nbaticketsystem.infrastructure.config;

import com.manuhcuartas.nbaticketsystem.domain.exception.ConcurrentBookingException;
import com.manuhcuartas.nbaticketsystem.domain.exception.SeatNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ConcurrentBookingException.class)
    public ProblemDetail handleConcurrency(ConcurrentBookingException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problem.setTitle("Concurrency Conflict");
        problem.setType(URI.create("https://api.nba-tickets.com/errors/concurrency"));
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(SeatNotFoundException.class)
    public ProblemDetail handleNotFound(SeatNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}