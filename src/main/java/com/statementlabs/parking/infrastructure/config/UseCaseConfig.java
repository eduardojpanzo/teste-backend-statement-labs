package com.statementlabs.parking.infrastructure.config;

import com.statementlabs.parking.application.usecase.CheckInUseCase;
import com.statementlabs.parking.application.usecase.CheckOutUseCase;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.domain.repository.TicketRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configura os Use Cases como Beans do Spring.
 *
 * Os Use Cases não têm @Service — são Java puro.
 * O Spring só os conhece aqui, na Infrastructure.
 * Isto mantém a Application completamente desacoplada do Spring.
 */
@Configuration
public class UseCaseConfig {

    @Bean
    public CheckInUseCase checkInUseCase(SpotRepository spotRepository,
                                         TicketRepository ticketRepository) {
        return new CheckInUseCase(spotRepository, ticketRepository);
    }

    @Bean
    public CheckOutUseCase checkOutUseCase(SpotRepository spotRepository,
                                           TicketRepository ticketRepository) {
        return new CheckOutUseCase(spotRepository, ticketRepository);
    }
}