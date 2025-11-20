package com.manuhcuartas.nbaticketsystem.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Seat {

    private Long id;
    private String section;
    private String rowNumber;
    private Integer seatNumber;
    private SeatStatus status;
    private Long userId;

    private Long gameId;

    private Long version;

    public void reserve(Long userId) {
        if (this.status == SeatStatus.BOOKED) {
            throw new IllegalStateException("Seat already booked. Sorry.");
        }
        this.status = SeatStatus.BOOKED;
        this.userId = userId;
    }
}