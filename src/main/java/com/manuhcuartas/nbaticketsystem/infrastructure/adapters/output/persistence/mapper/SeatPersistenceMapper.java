package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.mapper;

import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity.SeatEntity;
import org.springframework.stereotype.Component;

@Component
public class SeatPersistenceMapper {

    public SeatEntity toEntity(Seat seat) {
        if (seat == null) return null;

        return SeatEntity.builder()
                .id(seat.getId())
                .section(seat.getSection())
                .rowNumber(seat.getRowNumber())
                .seatNumber(seat.getSeatNumber())
                .status(seat.getStatus())
                .userId(seat.getUserId())
                .gameId(seat.getGameId())
                .version(seat.getVersion())
                .build();
    }

    public Seat toDomain(SeatEntity entity) {
        if (entity == null) return null;

        return Seat.builder()
                .id(entity.getId())
                .section(entity.getSection())
                .rowNumber(entity.getRowNumber())
                .seatNumber(entity.getSeatNumber())
                .status(entity.getStatus())
                .userId(entity.getUserId())
                .gameId(entity.getGameId())
                .version(entity.getVersion())
                .build();
    }
}