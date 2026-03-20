package com.statementlabs.parking.presentation.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Dados para registar a saída de um veículo")
public record CheckOutRequest(

        @NotBlank(message = "O identificador é obrigatório (ticket ID ou matrícula)")
        @Schema(
            description = "ID do ticket ou matrícula do veículo",
            example = "a1b2c3d4-e5f6-..."
        )
        String identifier

) {}