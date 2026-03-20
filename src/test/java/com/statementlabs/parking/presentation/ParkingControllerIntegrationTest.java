package com.statementlabs.parking.presentation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.statementlabs.parking.application.dto.CheckInResult;
import com.statementlabs.parking.application.dto.CheckOutResult;
import com.statementlabs.parking.application.usecase.CheckInUseCase;
import com.statementlabs.parking.application.usecase.CheckOutUseCase;
import com.statementlabs.parking.domain.exception.NoSpotAvailableException;
import com.statementlabs.parking.domain.exception.TicketNotFoundException;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.domain.repository.TicketRepository;
import com.statementlabs.parking.presentation.dto.CheckInRequest;
import com.statementlabs.parking.presentation.dto.CheckOutRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = com.statementlabs.parking.presentation.controller.ParkingController.class)
@DisplayName("ParkingController - Testes de Integração")
class ParkingControllerIntegrationTest {

    @Autowired private MockMvc       mockMvc;
    @Autowired private ObjectMapper  objectMapper;

    @MockBean private CheckInUseCase  checkInUseCase;
    @MockBean private CheckOutUseCase checkOutUseCase;
    @MockBean private SpotRepository  spotRepository;
    @MockBean private TicketRepository ticketRepository;

    // -----------------------------------------------------------------------
    // CHECK-IN
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("POST /check-in → 201 Created com ticket válido")
    void checkIn_shouldReturn201_whenSuccess() throws Exception {
        CheckInResult result = new CheckInResult(
                UUID.randomUUID().toString(),
                "ABC-1234",
                5,
                LocalDateTime.now()
        );

        when(checkInUseCase.execute(any())).thenReturn(result);

        mockMvc.perform(post("/api/parking/check-in")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CheckInRequest("ABC-1234"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.licensePlate").value("ABC-1234"))
                .andExpect(jsonPath("$.data.spotNumber").value(5));
    }

    @Test
    @DisplayName("POST /check-in → 409 Conflict quando sem vagas")
    void checkIn_shouldReturn409_whenNoSpotAvailable() throws Exception {
        when(checkInUseCase.execute(any()))
                .thenThrow(new NoSpotAvailableException());

        mockMvc.perform(post("/api/parking/check-in")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CheckInRequest("ABC-1234"))))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("POST /check-in → 400 Bad Request quando matrícula vazia")
    void checkIn_shouldReturn400_whenLicensePlateBlank() throws Exception {
        mockMvc.perform(post("/api/parking/check-in")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"licensePlate\": \"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    // -----------------------------------------------------------------------
    // CHECK-OUT
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("POST /check-out → 200 OK com resultado da estadia")
    void checkOut_shouldReturn200_whenSuccess() throws Exception {
        CheckOutResult result = new CheckOutResult(
                UUID.randomUUID().toString(),
                "ABC-1234",
                5,
                LocalDateTime.now().minusHours(2),
                LocalDateTime.now(),
                new BigDecimal("600.00")
        );

        when(checkOutUseCase.execute(any())).thenReturn(result);

        mockMvc.perform(post("/api/parking/check-out")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CheckOutRequest("ABC-1234"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.totalFare").value(600.00));
    }

    @Test
    @DisplayName("POST /check-out → 404 Not Found para ticket inexistente")
    void checkOut_shouldReturn404_whenTicketNotFound() throws Exception {
        when(checkOutUseCase.execute(any()))
                .thenThrow(new TicketNotFoundException("INVALIDO"));

        mockMvc.perform(post("/api/parking/check-out")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CheckOutRequest("INVALIDO"))))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }

    // -----------------------------------------------------------------------
    // CONSULTAS
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("GET /spots → 200 OK com lista de vagas")
    void getSpots_shouldReturn200_withSpotList() throws Exception {
        when(spotRepository.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/parking/spots"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("GET /active → 200 OK com veículos activos")
    void getActive_shouldReturn200_withActiveList() throws Exception {
        when(ticketRepository.findAllActive()).thenReturn(List.of());

        mockMvc.perform(get("/api/parking/active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}