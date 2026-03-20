package com.statementlabs.parking.application;

import com.statementlabs.parking.application.dto.CheckOutCommand;
import com.statementlabs.parking.application.dto.CheckOutResult;
import com.statementlabs.parking.application.usecase.CheckOutUseCase;
import com.statementlabs.parking.domain.exception.TicketNotFoundException;
import com.statementlabs.parking.domain.model.Spot;
import com.statementlabs.parking.domain.model.Ticket;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.domain.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CheckOutUseCase - Fluxo de Saída")
class CheckOutUseCaseTest {

    @Mock private SpotRepository   spotRepository;
    @Mock private TicketRepository ticketRepository;

    private CheckOutUseCase checkOutUseCase;

    @BeforeEach
    void setUp() {
        checkOutUseCase = new CheckOutUseCase(spotRepository, ticketRepository);
    }

    @Test
    @DisplayName("Deve registar check-out por ID do ticket")
    void shouldCheckOutByTicketId() {
        Ticket activeTicket = new Ticket("ABC-1234", 7);
        Spot occupiedSpot   = new Spot(7);
        occupiedSpot.occupy();

        when(ticketRepository.findById(activeTicket.getId()))
                .thenReturn(Optional.of(activeTicket));
        when(ticketRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        when(spotRepository.findAll()).thenReturn(List.of(occupiedSpot));
        when(spotRepository.save(any())).thenReturn(occupiedSpot);

        CheckOutResult result = checkOutUseCase.execute(
                new CheckOutCommand(activeTicket.getId())
        );

        assertNotNull(result.checkOutTime());
        assertNotNull(result.totalFare());
        assertTrue(result.totalFare().compareTo(java.math.BigDecimal.ZERO) > 0);
        assertTrue(occupiedSpot.isAvailable()); 
    }

    @Test
    @DisplayName("Deve registar check-out por matrícula")
    void shouldCheckOutByLicensePlate() {
        Ticket activeTicket = new Ticket("LDA-4321", 2);
        Spot occupiedSpot   = new Spot(2);
        occupiedSpot.occupy();

        when(ticketRepository.findById("LDA-4321")).thenReturn(Optional.empty());
        when(ticketRepository.findActiveByLicensePlate("LDA-4321"))
                .thenReturn(Optional.of(activeTicket));
        when(ticketRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        when(spotRepository.findAll()).thenReturn(List.of(occupiedSpot));
        when(spotRepository.save(any())).thenReturn(occupiedSpot);

        CheckOutResult result = checkOutUseCase.execute(
                new CheckOutCommand("LDA-4321")
        );

        assertEquals("LDA-4321", result.licensePlate());
        assertNotNull(result.totalFare());
    }

    @Test
    @DisplayName("Deve lançar TicketNotFoundException para identificador inválido")
    void shouldThrowWhenTicketNotFound() {
        when(ticketRepository.findById("INVALIDO")).thenReturn(Optional.empty());
        when(ticketRepository.findActiveByLicensePlate("INVALIDO"))
                .thenReturn(Optional.empty());

        assertThrows(TicketNotFoundException.class,
                () -> checkOutUseCase.execute(new CheckOutCommand("INVALIDO")));
    }
}