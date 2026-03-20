package com.statementlabs.parking.presentation.dto;

import com.statementlabs.parking.domain.model.Spot;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Estado de uma vaga do estacionamento")
public record SpotResponse(

        @Schema(description = "Número da vaga", example = "1")
        Integer number,

        @Schema(description = "Estado da vaga", example = "AVAILABLE")
        String status

) {
    public static SpotResponse from(Spot spot) {
        return new SpotResponse(spot.getNumber(), spot.getStatus().name());
    }
}