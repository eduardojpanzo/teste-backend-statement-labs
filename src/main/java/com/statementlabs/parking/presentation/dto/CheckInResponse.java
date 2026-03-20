package com.statementlabs.parking.presentation.dto;

import com.statementlabs.parking.application.dto.CheckInResult;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * DTO de resposta do check-in.
 * Construído a partir do CheckInResult da Application.
 */
@Schema(description = "Ticket gerado após a entrada do veículo")
public record CheckInResponse(

        @Schema(description = "ID único do ticket", example = "a1b2c3d4-...")
        String ticketId,

        @Schema(description = "Matrícula do veículo", example = "ABC-1234")
        String licensePlate,

        @Schema(description = "Número da vaga atribuída", example = "7")
        Integer spotNumber,

        @Schema(description = "Hora de entrada")
        LocalDateTime checkInTime,

        @Schema(description = "Mensagem informativa")
        String message

) {
    // Factory method — traduz Result da Application para Response HTTP
    public static CheckInResponse from(CheckInResult result) {
        return new CheckInResponse(
                result.ticketId(),
                result.licensePlate(),
                result.spotNumber(),
                result.checkInTime(),
                "Entrada registada com sucesso. Guarde o seu ticket ID."
        );
    }
}