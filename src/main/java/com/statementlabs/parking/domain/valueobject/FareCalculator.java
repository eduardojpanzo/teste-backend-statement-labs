package com.statementlabs.parking.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Value Object responsável pelo cálculo de tarifa.
 *
 * Regra de negócio:
 *   - Até 6 horas: 300 Kz por hora (proporcional)
 *   - Após 6 horas: 200 Kz por hora adicional (proporcional)
 *
 * É um Value Object porque:
 *   - Não tem identidade (não tem ID)
 *   - É imutável (só tem método estático)
 *   - Encapsula uma regra de negócio pura
 */
public final class FareCalculator {

    private static final BigDecimal RATE_FIRST_BLOCK  = new BigDecimal("300");
    private static final BigDecimal RATE_SECOND_BLOCK = new BigDecimal("200");
    private static final double     THRESHOLD_HOURS   = 6.0;

    private FareCalculator() {}

    /**
     * Calcula a tarifa com base no número de horas de permanência.
     *
     * @param hours tempo de permanência em horas (pode ser fraccionário)
     * @return valor total a pagar em Kz
     * @throws IllegalArgumentException se hours <= 0
     */
    public static BigDecimal calculate(double hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException(
                "O tempo de permanência deve ser maior que zero. Recebido: " + hours
            );
        }

        if (hours <= THRESHOLD_HOURS) {
            return calculateFirstBlock(hours);
        }

        return calculateFirstBlock(THRESHOLD_HOURS)
                .add(calculateSecondBlock(hours - THRESHOLD_HOURS));
    }

    private static BigDecimal calculateFirstBlock(double hours) {
        return RATE_FIRST_BLOCK
                .multiply(BigDecimal.valueOf(hours))
                .setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal calculateSecondBlock(double extraHours) {
        return RATE_SECOND_BLOCK
                .multiply(BigDecimal.valueOf(extraHours))
                .setScale(2, RoundingMode.HALF_UP);
    }
}