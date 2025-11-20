package com.manuhcuartas.nbaticketsystem.concurrency;

import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.domain.model.SeatStatus;
import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatRepositoryPort;
import com.manuhcuartas.nbaticketsystem.domain.service.SeatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class SeatConcurrencyTest {

    @Autowired
    private SeatService seatService;

    @Autowired
    private SeatRepositoryPort seatRepository;

    @Test
    void should_allow_only_one_booking_when_multiple_users_try_simultaneously() throws InterruptedException {
        // 1. PREPARACIÓN: Creamos un asiento virgen en BBDD
        Seat seat = Seat.builder()
                .section("101")
                .rowNumber("A")
                .seatNumber(99)
                .status(SeatStatus.AVAILABLE)
                .version(0L) // Empieza en versión 0
                .build();
        seat = seatRepository.save(seat);
        Long seatId = seat.getId();

        // 2. EL ATAQUE: Definimos 20 usuarios concurrentes
        int numberOfThreads = 20;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);
        CountDownLatch latch = new CountDownLatch(numberOfThreads);

        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failCount = new AtomicInteger(0);

        for (int i = 0; i < numberOfThreads; i++) {
            final long userId = i + 1000; // IDs de usuario: 1000, 1001, 1002...
            executorService.submit(() -> {
                try {
                    // Esperamos a que todos los hilos estén listos
                    // (Esto no es estricto en tests simples, pero ayuda a sincronizar)
                    // En este caso simple, ejecutamos directo y contamos.

                    seatService.reserveSeat(seatId, userId);
                    successCount.incrementAndGet(); // ¡Éxito!
                    System.out.println("✅ Usuario " + userId + " consiguió el asiento.");
                } catch (Exception e) {
                    failCount.incrementAndGet(); // ¡Fallo! (Esperado)
                    System.out.println("❌ Usuario " + userId + " falló: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }

        // 3. ESPERA: Esperamos a que terminen los 20 hilos
        latch.await();

        // 4. VERIFICACIÓN (El momento de la verdad)
        System.out.println("Resultados: Éxitos=" + successCount.get() + " | Fallos=" + failCount.get());

        // SOLO UNO debe haber tenido éxito
        assertEquals(1, successCount.get(), "Debería haber exactamente 1 reserva exitosa");
        // EL RESTO debe haber fallado
        assertEquals(numberOfThreads - 1, failCount.get(), "El resto deberían haber fallado por concurrencia");

        // Verificar estado final en BBDD
        Seat finalSeat = seatRepository.findById(seatId).get();
        assertEquals(SeatStatus.BOOKED, finalSeat.getStatus());
        assertEquals(1L, finalSeat.getVersion()); // La versión debería haber subido a 1
    }
}