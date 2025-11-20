package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity;

import com.manuhcuartas.nbaticketsystem.domain.model.SeatStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String section;
    private String rowNumber;
    private Integer seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    private Long userId;

    @Column(name = "game_id")
    private Long gameId;

    @Version
    private Long version; // Si al guardar, la versión en BBDD es distinta -> OptimisticLockException
}