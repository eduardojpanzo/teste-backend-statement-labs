package com.statementlabs.parking.infrastructure.persistence.adapter;

import com.statementlabs.parking.domain.model.Ticket;
import com.statementlabs.parking.domain.repository.TicketRepository;
import com.statementlabs.parking.infrastructure.persistence.entity.TicketJpaEntity;
import com.statementlabs.parking.infrastructure.persistence.repository.TicketJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter que implementa o contrato do Domain (TicketRepository)
 * usando Spring Data JPA.
 */
@Component
@RequiredArgsConstructor
public class TicketRepositoryAdapter implements TicketRepository {

    private final TicketJpaRepository jpaRepository;

    @Override
    public Ticket save(Ticket ticket) {
        TicketJpaEntity entity = TicketJpaEntity.fromDomain(ticket);
        return jpaRepository.save(entity).toDomain();
    }

    @Override
    public Optional<Ticket> findById(String id) {
        return jpaRepository.findById(id)
                .map(TicketJpaEntity::toDomain);
    }

    @Override
    public Optional<Ticket> findActiveByLicensePlate(String licensePlate) {
        return jpaRepository
                .findByLicensePlateAndStatus(licensePlate, Ticket.Status.ACTIVE)
                .map(TicketJpaEntity::toDomain);
    }

    @Override
    public List<Ticket> findAllActive() {
        return jpaRepository
                .findAllByStatus(Ticket.Status.ACTIVE)
                .stream()
                .map(TicketJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Ticket> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(TicketJpaEntity::toDomain)
                .toList();
    }
}