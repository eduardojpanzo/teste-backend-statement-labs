package com.statementlabs.parking.presentation.dto;

import com.statementlabs.parking.application.dto.CheckOutResult;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Resumo da estadia após saída do veículo")
public record CheckOutResponse(

        @Schema(description = "ID do ticket")
        String ticketId,

        @Schema(description = "Matrícula do veículo", example = "ABC-1234")
        String licensePlate,

        @Schema(description = "Número da vaga", example = "7")
        Integer spotNumber,

        @Schema(description = "Hora de entrada")
        LocalDateTime checkInTime,

        @Schema(description = "Hora de saída")
        LocalDateTime checkOutTime,

        @Schema(description = "Valor total a pagar em Kz", example = "2200.00")
        BigDecimal totalFare,

        @Schema(description = "Mensagem informativa")
        String message

) {
    public static CheckOutResponse from(CheckOutResult result) {
        return new CheckOutResponse(
                result.ticketId(),
                result.licensePlate(),
                result.spotNumber(),
                result.checkInTime(),
                result.checkOutTime(),
                result.totalFare(),
                String.format("Saída registada. Total a pagar: %.2f Kz", result.totalFare())
        );
    }
}