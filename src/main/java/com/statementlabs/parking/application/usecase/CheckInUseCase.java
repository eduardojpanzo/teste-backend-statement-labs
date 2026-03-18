package com.statementlabs.parking.application.usecase;

import com.statementlabs.parking.application.dto.CheckInCommand;
import com.statementlabs.parking.application.dto.CheckInResult;
import com.statementlabs.parking.domain.exception.NoSpotAvailableException;
import com.statementlabs.parking.domain.model.Spot;
import com.statementlabs.parking.domain.model.Ticket;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.domain.repository.TicketRepository;

/**
 * Caso de uso: Registar entrada de um veículo no estacionamento.
 *
 * Depende apenas de interfaces do Domain.
 * Não sabe nada sobre Spring, JPA ou HTTP.
 */
public class CheckInUseCase {

    private final SpotRepository   spotRepository;
    private final TicketRepository ticketRepository;

    public CheckInUseCase(SpotRepository spotRepository,
                          TicketRepository ticketRepository) {
        this.spotRepository   = spotRepository;
        this.ticketRepository = ticketRepository;
    }

    public CheckInResult execute(CheckInCommand command) {

        Spot spot = spotRepository.findFirstAvailable()
                .orElseThrow(NoSpotAvailableException::new);

        spot.occupy();
        spotRepository.save(spot);

        Ticket ticket = new Ticket(command.licensePlate(), spot.getNumber());
        ticketRepository.save(ticket);

        return new CheckInResult(
                ticket.getId(),
                ticket.getLicensePlate(),
                ticket.getSpotNumber(),
                ticket.getCheckInTime()
        );
    }
}