package com.statementlabs.parking.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Resultado do check-out.
 * Contém os dados completos da estadia e o valor a pagar.
 */
public record CheckOutResult(
        String        ticketId,
        String        licensePlate,
        Integer       spotNumber,
        LocalDateTime checkInTime,
        LocalDateTime checkOutTime,
        BigDecimal    totalFare
) {}