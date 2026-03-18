package com.statementlabs.parking.domain.model;

import com.statementlabs.parking.domain.valueobject.FareCalculator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

/**
 * Entidade que representa o ticket de uma estadia no estacionamento.
 *
 * Ciclo de vida:
 *   ACTIVE  → veículo entrou, ainda está no estacionamento
 *   CLOSED  → veículo saiu, tarifa calculada
 */
public class Ticket {

    public enum Status {
        ACTIVE,
        CLOSED
    }

    private final String        id;
    private final String        licensePlate;
    private final Integer       spotNumber;
    private final LocalDateTime checkInTime;
    private LocalDateTime       checkOutTime;
    private BigDecimal          totalFare;
    private Status              status;

    public Ticket(String licensePlate, Integer spotNumber) {
        validateLicensePlate(licensePlate);
        this.id           = UUID.randomUUID().toString();
        this.licensePlate = licensePlate.toUpperCase().trim();
        this.spotNumber   = spotNumber;
        this.checkInTime  = LocalDateTime.now();
        this.status       = Status.ACTIVE;
    }

    public Ticket(String id, String licensePlate, Integer spotNumber,
                  LocalDateTime checkInTime, LocalDateTime checkOutTime,
                  BigDecimal totalFare, Status status) {
        this.id           = id;
        this.licensePlate = licensePlate;
        this.spotNumber   = spotNumber;
        this.checkInTime  = checkInTime;
        this.checkOutTime = checkOutTime;
        this.totalFare    = totalFare;
        this.status       = status;
    }


    public void checkOut() {
        if (this.status == Status.CLOSED) {
            throw new IllegalStateException(
                "Este ticket já foi encerrado."
            );
        }
        this.checkOutTime = LocalDateTime.now();
        this.totalFare    = FareCalculator.calculate(calculateHours());
        this.status       = Status.CLOSED;
    }


    private double calculateHours() {
        long minutes = ChronoUnit.MINUTES.between(checkInTime, checkOutTime);
        if (minutes < 1) minutes = 1; // mínimo de cobrança: 1 minuto
        return minutes / 60.0;
    }

    public boolean isActive() {
        return this.status == Status.ACTIVE;
    }


    public String        getId()           {
        return id;
    }
    public String        getLicensePlate() {
        return licensePlate; 
    }
    public Integer       getSpotNumber()   {
        return spotNumber;   
    }
    public LocalDateTime getCheckInTime()  {
        return checkInTime;  
    }
    public LocalDateTime getCheckOutTime() {
        return checkOutTime; 
    }
    public BigDecimal    getTotalFare()    {
        return totalFare;    
    }
    public Status        getStatus()       {
        return status;       
    }

    private void validateLicensePlate(String plate) {
        if (plate == null || plate.isBlank()) {
            throw new IllegalArgumentException("A matrícula não pode ser nula ou vazia.");
        }
    }
}