package com.statementlabs.parking.domain.repository;

import com.statementlabs.parking.domain.model.Ticket;

import java.util.List;
import java.util.Optional;

/**
 * Contrato do repositório de tickets.
 */
public interface TicketRepository {

    Ticket save(Ticket ticket);

    Optional<Ticket> findById(String id);

    Optional<Ticket> findActiveByLicensePlate(String licensePlate);

    List<Ticket> findAllActive();

    List<Ticket> findAll();
}