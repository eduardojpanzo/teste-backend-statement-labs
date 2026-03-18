package com.statementlabs.parking.application.dto;

/**
 * Command de entrada para o caso de uso de check-in.
 * Imutável — transporta apenas os dados necessários.
 */
public record CheckInCommand(String licensePlate) {

    public CheckInCommand {
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new IllegalArgumentException(
                "A matrícula não pode ser nula ou vazia."
            );
        }
    }
}