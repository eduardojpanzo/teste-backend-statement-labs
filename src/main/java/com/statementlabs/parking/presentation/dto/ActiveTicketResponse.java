package com.statementlabs.parking.presentation.dto;

import com.statementlabs.parking.domain.model.Ticket;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Veículo actualmente estacionado")
public record ActiveTicketResponse(

        @Schema(description = "ID do ticket")
        String ticketId,

        @Schema(description = "Matrícula", example = "ABC-1234")
        String licensePlate,

        @Schema(description = "Número da vaga", example = "7")
        Integer spotNumber,

        @Schema(description = "Hora de entrada")
        LocalDateTime checkInTime

) {
    public static ActiveTicketResponse from(Ticket ticket) {
        return new ActiveTicketResponse(
                ticket.getId(),
                ticket.getLicensePlate(),
                ticket.getSpotNumber(),
                ticket.getCheckInTime()
        );
    }
}