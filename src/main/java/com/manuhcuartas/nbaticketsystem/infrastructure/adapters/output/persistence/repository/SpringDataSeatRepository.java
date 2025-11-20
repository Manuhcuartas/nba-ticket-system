package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.repository;

import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity.SeatEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataSeatRepository extends JpaRepository<SeatEntity, Long> {

    List<SeatEntity> findAllByGameId(Long gameId);

    Optional<SeatEntity> findBySectionAndRowNumberAndSeatNumber(String section, String rowNumber, Integer seatNumber);
}
