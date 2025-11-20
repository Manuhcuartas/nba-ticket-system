package com.manuhcuartas.nbaticketsystem.infrastructure.config;

import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatCachePort;
import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatRepositoryPort;
import com.manuhcuartas.nbaticketsystem.domain.service.SeatService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public SeatService seatService(SeatRepositoryPort seatRepositoryPort, SeatCachePort seatCachePort) {
        return new SeatService(seatRepositoryPort, seatCachePort);
    }
}