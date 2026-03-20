package com.statementlabs.parking.infrastructure.persistence.adapter;

import com.statementlabs.parking.domain.model.Spot;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.infrastructure.persistence.entity.SpotJpaEntity;
import com.statementlabs.parking.infrastructure.persistence.repository.SpotJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter que implementa o contrato do Domain (SpotRepository)
 * usando Spring Data JPA por baixo.
 *
 * O Domain define o contrato.
 * A Infrastructure o implementa.
 * Nunca ao contrário.
 */
@Component
@RequiredArgsConstructor
public class SpotRepositoryAdapter implements SpotRepository {

    private final SpotJpaRepository jpaRepository;

    @Override
    public Optional<Spot> findFirstAvailable() {
        return jpaRepository
                .findFirstByStatus(Spot.Status.AVAILABLE)
                .map(SpotJpaEntity::toDomain);
    }

    @Override
    public List<Spot> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(SpotJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Spot> findAllAvailable() {
        return jpaRepository
                .findAllByStatus(Spot.Status.AVAILABLE)
                .stream()
                .map(SpotJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Spot> findAllOccupied() {
        return jpaRepository
                .findAllByStatus(Spot.Status.OCCUPIED)
                .stream()
                .map(SpotJpaEntity::toDomain)
                .toList();
    }

    @Override
    public Spot save(Spot spot) {
        SpotJpaEntity entity = SpotJpaEntity.fromDomain(spot);
        return jpaRepository.save(entity).toDomain();
    }
}