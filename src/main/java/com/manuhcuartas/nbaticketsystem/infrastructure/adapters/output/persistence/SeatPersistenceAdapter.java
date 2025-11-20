package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence;

import com.manuhcuartas.nbaticketsystem.domain.exception.ConcurrentBookingException;
import com.manuhcuartas.nbaticketsystem.domain.model.Seat;
import com.manuhcuartas.nbaticketsystem.domain.ports.output.SeatRepositoryPort;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity.SeatEntity;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.mapper.SeatPersistenceMapper;
import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.repository.SpringDataSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SeatPersistenceAdapter implements SeatRepositoryPort {

    private final SpringDataSeatRepository repository;
    private final SeatPersistenceMapper mapper;

    @Override
    public Optional<Seat> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Seat> findAllByGameId(Long gameId) {
        return repository.findAllByGameId(gameId).stream()
                .map(mapper::toDomain).
                toList();
    }

    @Override
    public Seat save(Seat seat) {
        SeatEntity entity = mapper.toEntity(seat);

        try {
            SeatEntity saved = repository.save(entity);
            return mapper.toDomain(saved);
        } catch (ObjectOptimisticLockingFailureException e) {
            throw new ConcurrentBookingException("Somebody has already booked this seat");
        }
    }
}