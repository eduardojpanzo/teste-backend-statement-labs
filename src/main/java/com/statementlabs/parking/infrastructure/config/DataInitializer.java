package com.statementlabs.parking.infrastructure.config;

import com.statementlabs.parking.infrastructure.persistence.entity.SpotJpaEntity;
import com.statementlabs.parking.infrastructure.persistence.repository.SpotJpaRepository;
import com.statementlabs.parking.domain.model.Spot;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Inicializa as 50 vagas do estacionamento na primeira execução.
 * Usa CommandLineRunner — executa após o contexto Spring estar pronto.
 * É idempotente: só cria vagas se não existirem.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private static final int TOTAL_SPOTS = 50;

    private final SpotJpaRepository spotJpaRepository;

    @Override
    public void run(String... args) {
        long existingSpots = spotJpaRepository.count();

        if (existingSpots == 0) {
            List<SpotJpaEntity> spots = IntStream.rangeClosed(1, TOTAL_SPOTS)
                    .mapToObj(number -> new SpotJpaEntity(number, Spot.Status.AVAILABLE))
                    .toList();

            spotJpaRepository.saveAll(spots);
            log.info("✅ {} vagas inicializadas com sucesso.", TOTAL_SPOTS);
        } else {
            log.info("ℹ️  {} vagas já existem. Inicialização ignorada.", existingSpots);
        }
    }
}