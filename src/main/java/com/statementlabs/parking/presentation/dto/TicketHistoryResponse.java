package com.statementlabs.parking.presentation.dto;

import com.statementlabs.parking.domain.model.Ticket;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Registo histórico de uma estadia")
public record TicketHistoryResponse(

        String        ticketId,
        String        licensePlate,
        Integer       spotNumber,
        LocalDateTime checkInTime,
        LocalDateTime checkOutTime,
        BigDecimal    totalFare,
        String        status

) {
    public static TicketHistoryResponse from(Ticket ticket) {
        return new TicketHistoryResponse(
                ticket.getId(),
                ticket.getLicensePlate(),
                ticket.getSpotNumber(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime(),
                ticket.getTotalFare(),
                ticket.getStatus().name()
        );
    }
}