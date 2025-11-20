package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.model;

public record SeatResponse(
        Long id,
        String section,
        String row,
        Integer number,
        String status,
        Long userId
) {
}