package com.manuhcuartas.nbaticketsystem.domain.exception;

public class ConcurrentBookingException extends RuntimeException {

    public ConcurrentBookingException(String message) {
        super(message);
    }

}