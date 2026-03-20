package com.statementlabs.parking.infrastructure.persistence.repository;

import com.statementlabs.parking.domain.model.Spot;
import com.statementlabs.parking.infrastructure.persistence.entity.SpotJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpotJpaRepository extends JpaRepository<SpotJpaEntity, Integer> {

    Optional<SpotJpaEntity> findFirstByStatus(Spot.Status status);

    List<SpotJpaEntity> findAllByStatus(Spot.Status status);
}