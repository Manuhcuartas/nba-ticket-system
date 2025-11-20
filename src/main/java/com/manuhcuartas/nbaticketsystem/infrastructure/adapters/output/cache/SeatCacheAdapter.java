package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.cache;

import com.manuhcuartas.nbaticketsystem.domain.dto.SeatCacheDto;
import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.domain.model.SeatStatus;
import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatCachePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SeatCacheAdapter implements SeatCachePort {
    private final RedisCacheAdapter redisAdapter;

    @Override
    public List<Seat> getSeatsFromCache(Long gameId) {
        List<SeatCacheDto> dtos = redisAdapter.getSeats(gameId);

        if (dtos == null) return null;

        return dtos.stream().map(d -> Seat.builder()
                .id(d.id())
                .section(d.section())
                .rowNumber(d.row())
                .seatNumber(d.number())
                .status(SeatStatus.valueOf(d.status()))
                .userId(d.userId())
                .build()).toList();
    }

    @Override
    public void saveSeatsToCache(Long gameId, List<Seat> seats) {
        List<SeatCacheDto> dtos = seats.stream().map(s -> new SeatCacheDto(
                s.getId(), s.getSection(), s.getRowNumber(), s.getSeatNumber(),
                s.getStatus().name(), s.getUserId()
        )).toList();

        redisAdapter.saveSeats(gameId, dtos);
    }

    @Override
    public void clearCache(Long gameId) {
        redisAdapter.invalidate(gameId);
    }
}
