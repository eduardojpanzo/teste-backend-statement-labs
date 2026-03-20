package com.statementlabs.parking.application;

import com.statementlabs.parking.application.dto.CheckInCommand;
import com.statementlabs.parking.application.dto.CheckInResult;
import com.statementlabs.parking.application.usecase.CheckInUseCase;
import com.statementlabs.parking.domain.exception.NoSpotAvailableException;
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

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CheckInUseCase - Fluxo de Entrada")
class CheckInUseCaseTest {

    @Mock private SpotRepository   spotRepository;
    @Mock private TicketRepository ticketRepository;

    private CheckInUseCase checkInUseCase;

    @BeforeEach
    void setUp() {
        checkInUseCase = new CheckInUseCase(spotRepository, ticketRepository);
    }

    @Test
    @DisplayName("Deve registar check-in e retornar ticket válido")
    void shouldRegisterCheckInAndReturnTicket() {
        Spot availableSpot = new Spot(5);
        when(spotRepository.findFirstAvailable()).thenReturn(Optional.of(availableSpot));
        when(spotRepository.save(any(Spot.class))).thenReturn(availableSpot);
        when(ticketRepository.save(any(Ticket.class))).thenAnswer(inv -> inv.getArgument(0));

        CheckInCommand command = new CheckInCommand("ABC-1234");

        CheckInResult result = checkInUseCase.execute(command);

        assertNotNull(result.ticketId());
        assertEquals("ABC-1234", result.licensePlate());
        assertEquals(5, result.spotNumber());
        assertNotNull(result.checkInTime());

        verify(spotRepository, times(1)).findFirstAvailable();
        verify(spotRepository, times(1)).save(any(Spot.class));
        verify(ticketRepository, times(1)).save(any(Ticket.class));
    }

    @Test
    @DisplayName("Deve lançar NoSpotAvailableException quando não há vagas")
    void shouldThrowWhenNoSpotAvailable() {
        when(spotRepository.findFirstAvailable()).thenReturn(Optional.empty());

        CheckInCommand command = new CheckInCommand("ABC-1234");

        assertThrows(NoSpotAvailableException.class,
                () -> checkInUseCase.execute(command));

        verify(ticketRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve ocupar a vaga após o check-in")
    void shouldOccupySpotAfterCheckIn() {
        Spot availableSpot = new Spot(3);
        when(spotRepository.findFirstAvailable()).thenReturn(Optional.of(availableSpot));
        when(spotRepository.save(any())).thenReturn(availableSpot);
        when(ticketRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        checkInUseCase.execute(new CheckInCommand("XYZ-9999"));

        assertFalse(availableSpot.isAvailable());
    }
}