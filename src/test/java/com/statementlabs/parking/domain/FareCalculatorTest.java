package com.statementlabs.parking.domain;

import com.statementlabs.parking.domain.valueobject.FareCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("FareCalculator - Regras de Tarifa")
class FareCalculatorTest {

    @Test
    @DisplayName("Deve cobrar 300 Kz por hora nas primeiras 6 horas - 1 hora")
    void shouldCharge300PerHourForFirstHour() {
        BigDecimal fare = FareCalculator.calculate(1);
        assertEquals(new BigDecimal("300.00"), fare);
    }

    @Test
    @DisplayName("Deve cobrar 1800 Kz para exactamente 6 horas")
    void shouldCharge1800ForExactlySixHours() {
        BigDecimal fare = FareCalculator.calculate(6);
        assertEquals(new BigDecimal("1800.00"), fare);
    }

    @Test
    @DisplayName("Deve cobrar 2200 Kz para 8 horas — exemplo do enunciado")
    void shouldCharge2200ForEightHours() {
        BigDecimal fare = FareCalculator.calculate(8);
        assertEquals(new BigDecimal("2200.00"), fare);
    }

    @Test
    @DisplayName("Deve cobrar 2600 Kz para 10 horas")
    void shouldCharge2600ForTenHours() {
        BigDecimal fare = FareCalculator.calculate(10);
        assertEquals(new BigDecimal("2600.00"), fare);
    }

    @Test
    @DisplayName("Deve cobrar proporcional para fracções de hora — 30 minutos")
    void shouldChargeProportionalForHalfHour() {
        BigDecimal fare = FareCalculator.calculate(0.5);
        assertEquals(new BigDecimal("150.00"), fare);
    }

    @Test
    @DisplayName("Deve cobrar proporcional após 6 horas — 6.5 horas")
    void shouldChargeProportionalAfterSixHours() {
        BigDecimal fare = FareCalculator.calculate(6.5);
        assertEquals(new BigDecimal("1900.00"), fare);
    }

    @Test
    @DisplayName("Não deve aceitar horas negativas")
    void shouldRejectNegativeHours() {
        assertThrows(IllegalArgumentException.class,
                () -> FareCalculator.calculate(-1));
    }

    @Test
    @DisplayName("Não deve aceitar zero horas")
    void shouldRejectZeroHours() {
        assertThrows(IllegalArgumentException.class,
                () -> FareCalculator.calculate(0));
    }
}