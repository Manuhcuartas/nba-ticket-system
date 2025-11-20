package com.manuhcuartas.nbaticketsystem.domain.ports.output;

import com.manuhcuartas.nbaticketsystem.domain.model.Seat;

import java.util.List;
import java.util.Optional;

public interface SeatRepositoryPort {
    Seat save(Seat seat);

    Optional<Seat> findById(Long id);

    List<Seat> findAllByGameId(Long gameId);
}
