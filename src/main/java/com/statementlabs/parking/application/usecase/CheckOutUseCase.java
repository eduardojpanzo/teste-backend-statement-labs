package com.statementlabs.parking.application.usecase;

import com.statementlabs.parking.application.dto.CheckOutCommand;
import com.statementlabs.parking.application.dto.CheckOutResult;
import com.statementlabs.parking.domain.exception.TicketNotFoundException;
import com.statementlabs.parking.domain.model.Spot;
import com.statementlabs.parking.domain.model.Ticket;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.domain.repository.TicketRepository;

import java.util.Optional;

/**
 * Caso de uso: Registar saída de um veículo do estacionamento.
 */
public class CheckOutUseCase {

    private final SpotRepository   spotRepository;
    private final TicketRepository ticketRepository;

    public CheckOutUseCase(SpotRepository spotRepository,
                           TicketRepository ticketRepository) {
        this.spotRepository   = spotRepository;
        this.ticketRepository = ticketRepository;
    }

    public CheckOutResult execute(CheckOutCommand command) {

        Ticket ticket = findActiveTicket(command.identifier());

        ticket.checkOut();
        ticketRepository.save(ticket);

        Spot spot = findSpotByNumber(ticket.getSpotNumber());
        spot.release();
        spotRepository.save(spot);

        return new CheckOutResult(
                ticket.getId(),
                ticket.getLicensePlate(),
                ticket.getSpotNumber(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime(),
                ticket.getTotalFare()
        );
    }


    private Ticket findActiveTicket(String identifier) {
        Optional<Ticket> byId = ticketRepository.findById(identifier);
        if (byId.isPresent() && byId.get().isActive()) {
            return byId.get();
        }

        return ticketRepository.findActiveByLicensePlate(identifier)
                .orElseThrow(() -> new TicketNotFoundException(identifier));
    }

    private Spot findSpotByNumber(Integer spotNumber) {
        return spotRepository.findAll()
                .stream()
                .filter(s -> s.getNumber().equals(spotNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                    "Vaga " + spotNumber + " não encontrada. Estado inconsistente."
                ));
    }
}