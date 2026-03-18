package com.statementlabs.parking.domain.exception;

public class NoSpotAvailableException extends RuntimeException {

    public NoSpotAvailableException() {
        super("Não existe nenhuma vaga disponível no momento.");
    }
}