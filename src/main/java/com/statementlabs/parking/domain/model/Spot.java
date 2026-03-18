package com.statementlabs.parking.domain.model;

/**
 * Entidade que representa uma vaga do estacionamento.
 *
 * É uma Entidade porque:
 *   - Tem identidade única (number)
 *   - Tem ciclo de vida (LIVRE → OCUPADO → LIVRE)
 *   - Encapsula o seu próprio comportamento
 */
public class Spot {

    public enum Status {
        AVAILABLE,  
        OCCUPIED    
    }

    private final Integer number;
    private Status status;

    public Spot(Integer number) {
        if (number == null || number < 1 || number > 50) {
            throw new IllegalArgumentException(
                "O número da vaga deve estar entre 1 e 50. Recebido: " + number
            );
        }
        this.number = number;
        this.status = Status.AVAILABLE;
    }


    public void occupy() {
        if (this.status == Status.OCCUPIED) {
            throw new IllegalStateException(
                "A vaga " + number + " já está ocupada."
            );
        }
        this.status = Status.OCCUPIED;
    }

    public void release() {
        if (this.status == Status.AVAILABLE) {
            throw new IllegalStateException(
                "A vaga " + number + " já está livre."
            );
        }
        this.status = Status.AVAILABLE;
    }

    public boolean isAvailable() {
        return this.status == Status.AVAILABLE;
    }


    public Integer getNumber() {
        return number; 
    }
    public Status getStatus()  {
        return status;  
    }
}