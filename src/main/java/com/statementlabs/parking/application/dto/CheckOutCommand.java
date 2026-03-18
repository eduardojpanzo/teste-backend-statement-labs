package com.statementlabs.parking.application.dto;

/**
 * Command de entrada para o caso de uso de check-out.
 * O identificador pode ser o ID do ticket ou a matrícula do veículo.
 */
public record CheckOutCommand(String identifier) {

    public CheckOutCommand {
        if (identifier == null || identifier.isBlank()) {
            throw new IllegalArgumentException(
                "O identificador (ticket ID ou matrícula) não pode ser vazio."
            );
        }
    }
}