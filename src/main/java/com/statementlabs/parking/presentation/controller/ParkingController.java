package com.statementlabs.parking.presentation.controller;

import com.statementlabs.parking.application.dto.CheckInCommand;
import com.statementlabs.parking.application.dto.CheckOutCommand;
import com.statementlabs.parking.application.usecase.CheckInUseCase;
import com.statementlabs.parking.application.usecase.CheckOutUseCase;
import com.statementlabs.parking.domain.repository.SpotRepository;
import com.statementlabs.parking.domain.repository.TicketRepository;
import com.statementlabs.parking.presentation.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST do sistema de estacionamento.
 *
 * Responsabilidades:
 *   - Receber e validar requests HTTP
 *   - Traduzir Request → Command
 *   - Chamar o Use Case adequado
 *   - Traduzir Result → Response HTTP
 *
 * O que NÃO faz:
 *   - Não aplica regras de negócio
 *   - Não acede a repositórios directamente
 *   - Não conhece entidades do Domain
 */
@RestController
@RequestMapping("/api/parking")
@RequiredArgsConstructor
@Tag(name = "Parking", description = "Gestão do estacionamento — vagas, entradas e saídas")
public class ParkingController {

    private final CheckInUseCase  checkInUseCase;
    private final CheckOutUseCase checkOutUseCase;

    // Para as consultas simples usamos os repositórios via interfaces do Domain
    // Numa aplicação maior, criaríamos Use Cases específicos para cada consulta
    private final SpotRepository   spotRepository;
    private final TicketRepository ticketRepository;

    // -----------------------------------------------------------------------
    // CHECK-IN
    // -----------------------------------------------------------------------

    @PostMapping("/check-in")
    @Operation(
        summary     = "Registar entrada de veículo",
        description = "Atribui automaticamente uma vaga disponível e gera um ticket"
    )
    public ResponseEntity<ApiResponse<CheckInResponse>> checkIn(
            @Valid @RequestBody CheckInRequest request) {

        CheckInCommand  command = new CheckInCommand(request.licensePlate());
        CheckInResponse response = CheckInResponse.from(checkInUseCase.execute(command));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response));
    }

    // -----------------------------------------------------------------------
    // CHECK-OUT
    // -----------------------------------------------------------------------

    @PostMapping("/check-out")
    @Operation(
        summary     = "Registar saída de veículo",
        description = "Aceita ticket ID ou matrícula. Calcula tarifa e liberta a vaga."
    )
    public ResponseEntity<ApiResponse<CheckOutResponse>> checkOut(
            @Valid @RequestBody CheckOutRequest request) {

        CheckOutCommand  command  = new CheckOutCommand(request.identifier());
        CheckOutResponse response = CheckOutResponse.from(checkOutUseCase.execute(command));

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    // -----------------------------------------------------------------------
    // CONSULTAS
    // -----------------------------------------------------------------------

    @GetMapping("/spots")
    @Operation(
        summary     = "Listar todas as vagas",
        description = "Devolve todas as 50 vagas com o seu estado actual"
    )
    public ResponseEntity<ApiResponse<List<SpotResponse>>> getAllSpots() {
        List<SpotResponse> spots = spotRepository.findAll()
                .stream()
                .map(SpotResponse::from)
                .toList();

        return ResponseEntity.ok(ApiResponse.success(spots));
    }

    @GetMapping("/spots/available")
    @Operation(
        summary     = "Listar vagas disponíveis",
        description = "Devolve apenas as vagas com estado AVAILABLE"
    )
    public ResponseEntity<ApiResponse<List<SpotResponse>>> getAvailableSpots() {
        List<SpotResponse> spots = spotRepository.findAllAvailable()
                .stream()
                .map(SpotResponse::from)
                .toList();

        return ResponseEntity.ok(ApiResponse.success(spots));
    }

    @GetMapping("/active")
    @Operation(
        summary     = "Veículos actualmente estacionados",
        description = "Devolve todos os tickets com estado ACTIVE"
    )
    public ResponseEntity<ApiResponse<List<ActiveTicketResponse>>> getActiveVehicles() {
        List<ActiveTicketResponse> active = ticketRepository.findAllActive()
                .stream()
                .map(ActiveTicketResponse::from)
                .toList();

        return ResponseEntity.ok(ApiResponse.success(active));
    }

    @GetMapping("/history")
    @Operation(
        summary     = "Histórico completo de estadias",
        description = "Devolve todos os tickets — activos e encerrados"
    )
    public ResponseEntity<ApiResponse<List<TicketHistoryResponse>>> getHistory() {
        List<TicketHistoryResponse> history = ticketRepository.findAll()
                .stream()
                .map(TicketHistoryResponse::from)
                .toList();

        return ResponseEntity.ok(ApiResponse.success(history));
    }
}