package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest;

import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.domain.service.SeatService;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.mapper.SeatRestMapper;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.model.ReserveSeatRequest;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.model.SeatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/seats")
@RequiredArgsConstructor
public class SeatRestController {

    private final SeatService seatService;
    private final SeatRestMapper mapper;

    // Endpoint simple para ver qué hay libre
    @GetMapping("/game/{gameId}")
    public ResponseEntity<List<SeatResponse>> getSeats(@PathVariable Long gameId) {
        List<SeatResponse> seats = seatService.getAllSeats(gameId).stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.ok(seats);
    }

    // EL ENDPOINT DE RESERVA
    @PostMapping("/{seatId}/reserve")
    public ResponseEntity<SeatResponse> reserveSeat(
            @PathVariable Long seatId,
            @RequestBody ReserveSeatRequest request) {

        Seat reservedSeat = seatService.reserveSeat(seatId, request.userId());
        return ResponseEntity.ok(mapper.toResponse(reservedSeat));
    }
}