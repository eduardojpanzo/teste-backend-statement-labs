package com.statementlabs.parking.infrastructure.persistence.repository;

import com.statementlabs.parking.domain.model.Ticket;
import com.statementlabs.parking.infrastructure.persistence.entity.TicketJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketJpaRepository extends JpaRepository<TicketJpaEntity, String> {

    Optional<TicketJpaEntity> findByLicensePlateAndStatus(
            String licensePlate,
            Ticket.Status status
    );

    List<TicketJpaEntity> findAllByStatus(Ticket.Status status);
}