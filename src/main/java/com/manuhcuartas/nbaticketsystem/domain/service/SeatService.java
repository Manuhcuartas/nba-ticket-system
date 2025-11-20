package com.manuhcuartas.nbaticketsystem.domain.service;

import com.manuhcuartas.nbaticketsystem.domain.exception.SeatNotFoundException;
import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatCachePort;
import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class SeatService {

    private final SeatRepositoryPort seatRepository;
    private final SeatCachePort seatCache;

    public List<Seat> getAllSeats(Long gameId) {
        // 1. Intentar leer de caché
        List<Seat> cachedSeats = seatCache.getSeatsFromCache(gameId);
        if (cachedSeats != null && !cachedSeats.isEmpty()) {
            log.info("🚀 CACHE HIT: Game {}", gameId); // Mucho más limpio
            return cachedSeats;
        }

        log.info("🐌 CACHE MISS: Game {}", gameId);
        // 2. Si no hay, leer de DB (Lento)
        List<Seat> dbSeats = seatRepository.findAllByGameId(gameId);

        // 3. Guardar en caché para la próxima
        seatCache.saveSeatsToCache(gameId, dbSeats);

        return dbSeats;
    }

    public Seat reserveSeat(Long seatId, Long userId) {
        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new SeatNotFoundException("Seat not found"));

        seat.reserve(userId);
        Seat savedSeat = seatRepository.save(seat);

        seatCache.clearCache(seat.getGameId());

        return savedSeat;
    }
}