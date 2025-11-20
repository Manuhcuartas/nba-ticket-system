package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.mapper;

import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.model.SeatResponse;
import org.springframework.stereotype.Component;

@Component
public class SeatRestMapper {

    public SeatResponse toResponse(Seat seat) {
        return new SeatResponse(
                seat.getId(),
                seat.getSection(),
                seat.getRowNumber(),
                seat.getSeatNumber(),
                seat.getStatus().name(),
                seat.getUserId()
        );
    }
}