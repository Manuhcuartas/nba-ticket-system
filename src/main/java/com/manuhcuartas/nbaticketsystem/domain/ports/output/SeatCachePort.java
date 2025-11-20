package com.manuhcuartas.nbaticketsystem.domain.ports.output;

import com.manuhcuartas.nbaticketsystem.domain.model.Seat;

import java.util.List;

public interface SeatCachePort {
    List<Seat> getSeatsFromCache(Long gameId);

    void saveSeatsToCache(Long gameId, List<Seat> seats);

    void clearCache(Long gameId);
}
