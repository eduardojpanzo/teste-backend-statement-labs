package com.statementlabs.parking.domain;

import com.statementlabs.parking.domain.model.Ticket;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Ticket - Ciclo de Vida")
class TicketTest {

    @Test
    @DisplayName("Novo ticket deve estar activo")
    void newTicketShouldBeActive() {
        Ticket ticket = new Ticket("ABC-1234", 1);
        assertTrue(ticket.isActive());
        assertEquals(Ticket.Status.ACTIVE, ticket.getStatus());
        assertNotNull(ticket.getId());
        assertNotNull(ticket.getCheckInTime());
        assertNull(ticket.getCheckOutTime());
        assertNull(ticket.getTotalFare());
    }

    @Test
    @DisplayName("Check-out deve encerrar o ticket e calcular tarifa")
    void checkOutShouldCloseTicketAndCalculateFare() {
        Ticket ticket = new Ticket("ABC-1234", 1);
        ticket.checkOut();

        assertFalse(ticket.isActive());
        assertEquals(Ticket.Status.CLOSED, ticket.getStatus());
        assertNotNull(ticket.getCheckOutTime());
        assertNotNull(ticket.getTotalFare());
        assertTrue(ticket.getTotalFare().compareTo(java.math.BigDecimal.ZERO) > 0);
    }

    @Test
    @DisplayName("Não deve fazer check-out num ticket já encerrado")
    void shouldNotCheckOutAlreadyClosedTicket() {
        Ticket ticket = new Ticket("ABC-1234", 1);
        ticket.checkOut();
        assertThrows(IllegalStateException.class, ticket::checkOut);
    }

    @Test
    @DisplayName("Não deve aceitar matrícula nula ou vazia")
    void shouldRejectInvalidLicensePlate() {
        assertThrows(IllegalArgumentException.class, () -> new Ticket(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new Ticket("  ", 1));
    }

    @Test
    @DisplayName("Matrícula deve ser normalizada para maiúsculas")
    void licensePlateShouldBeNormalized() {
        Ticket ticket = new Ticket("abc-1234", 1);
        assertEquals("ABC-1234", ticket.getLicensePlate());
    }
}