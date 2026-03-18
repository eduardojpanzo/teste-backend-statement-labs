package com.statementlabs.parking.application.dto;

import java.time.LocalDateTime;

/**
 * Resultado do check-in.
 * Contém os dados do ticket criado para devolver à Presentation.
 */
public record CheckInResult(
        String        ticketId,
        String        licensePlate,
        Integer       spotNumber,
        LocalDateTime checkInTime
) {}