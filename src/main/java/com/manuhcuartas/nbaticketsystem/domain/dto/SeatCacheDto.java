package com.manuhcuartas.nbaticketsystem.domain.dto;

import java.io.Serializable;

public record SeatCacheDto(
        Long id,
        String section,
        String row,
        Integer number,
        String status,
        Long userId
) implements Serializable {
}
