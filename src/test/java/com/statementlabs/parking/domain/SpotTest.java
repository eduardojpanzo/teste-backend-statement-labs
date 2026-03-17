package com.statementlabs.parking.domain;

import com.statementlabs.parking.domain.model.Spot;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Spot - Comportamento da Vaga")
class SpotTest {

    @Test
    @DisplayName("Nova vaga deve estar disponível")
    void newSpotShouldBeAvailable() {
        Spot spot = new Spot(1);
        assertTrue(spot.isAvailable());
        assertEquals(Spot.Status.AVAILABLE, spot.getStatus());
    }

    @Test
    @DisplayName("Deve ocupar uma vaga disponível")
    void shouldOccupyAvailableSpot() {
        Spot spot = new Spot(1);
        spot.occupy();
        assertFalse(spot.isAvailable());
        assertEquals(Spot.Status.OCCUPIED, spot.getStatus());
    }

    @Test
    @DisplayName("Deve libertar uma vaga ocupada")
    void shouldReleaseOccupiedSpot() {
        Spot spot = new Spot(1);
        spot.occupy();
        spot.release();
        assertTrue(spot.isAvailable());
    }

    @Test
    @DisplayName("Não deve ocupar uma vaga já ocupada")
    void shouldNotOccupyAlreadyOccupiedSpot() {
        Spot spot = new Spot(1);
        spot.occupy();
        assertThrows(IllegalStateException.class, spot::occupy);
    }

    @Test
    @DisplayName("Não deve aceitar número de vaga inválido")
    void shouldRejectInvalidSpotNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Spot(0));
        assertThrows(IllegalArgumentException.class, () -> new Spot(51));
        assertThrows(IllegalArgumentException.class, () -> new Spot(null));
    }
}