package com.statementlabs.parking.domain.exception;

public class TicketNotFoundException extends RuntimeException {

    public TicketNotFoundException(String identifier) {
        super("Ticket não encontrado para o identificador: " + identifier);
    }
}