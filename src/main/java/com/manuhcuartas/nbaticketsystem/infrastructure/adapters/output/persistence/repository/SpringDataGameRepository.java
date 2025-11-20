package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.repository;

import com.manuhcuartas.nbaticketsystem.infrastructure.adapters.output.persistence.entity.GameEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataGameRepository extends JpaRepository<GameEntity, Long> {
}