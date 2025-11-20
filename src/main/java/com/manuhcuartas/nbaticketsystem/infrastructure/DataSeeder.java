package com.manuhcuartas.nbaticketsystem.infrastructure;

import com.manuhcuartas.nbaticketsystem.domain.model.SeatStatus;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity.GameEntity;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity.SeatEntity;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.repository.SpringDataGameRepository;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.repository.SpringDataSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final SpringDataGameRepository gameRepository;
    private final SpringDataSeatRepository seatRepository;

    @Override
    public void run(String... args) throws Exception {
        if (seatRepository.count() == 0) {
            // 1. Crear el partido
            GameEntity game = GameEntity.builder()
                    .name("Lakers vs Celtics - Game 7")
                    .date(LocalDateTime.now().plusDays(7))
                    .build();
            game = gameRepository.save(game);

            // 2. Crear 50 asientos vinculados a ese ID
            List<SeatEntity> seats = new ArrayList<>();
            for (int i = 1; i <= 50; i++) {
                seats.add(SeatEntity.builder()
                        .section("101")
                        .rowNumber("A")
                        .seatNumber(i)
                        .status(SeatStatus.AVAILABLE)
                        .version(0L)
                        .gameId(game.getId())
                        .build());
            }
            seatRepository.saveAll(seats);
        }
    }
}