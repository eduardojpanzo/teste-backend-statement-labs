package com.statementlabs.parking.presentation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * DTO de entrada para o check-in.
 * As validações aqui são de formato — não de negócio.
 */
@Schema(description = "Dados necessários para registar a entrada de um veículo")
public record CheckInRequest(

        @NotBlank(message = "A matrícula é obrigatória")
        @Pattern(
            regexp = "^[A-Za-z0-9]{2,3}-?[0-9]{2,4}(-[A-Za-z]{2})?$",
            message = "Formato de matrícula inválido. Exemplos: ABC-1234, LD-12-AB"
        )
        @Schema(description = "Matrícula do veículo", example = "ABC-1234")
        String licensePlate

) {}