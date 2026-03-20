package com.statementlabs.parking.presentation.handler;

import com.statementlabs.parking.domain.exception.NoSpotAvailableException;
import com.statementlabs.parking.domain.exception.TicketNotFoundException;
import com.statementlabs.parking.presentation.dto.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * Tratamento global de erros — intercepta todas as excepções
 * e devolve respostas HTTP consistentes e sem stack traces.
 *
 * Hierarquia de handlers:
 *   - Erros de validação           → 400 Bad Request
 *   - Erros de negócio conhecidos  → 409 Conflict / 404 Not Found
 *   - Argumentos ilegais           → 400 Bad Request
 *   - Erros inesperados            → 500 Internal Server Error
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erros de validação (@Valid — campos inválidos)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        String errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));

        log.warn("Erro de validação: {}", errors);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Dados inválidos: " + errors));
    }

    // Sem vagas disponíveis (regra de negócio)
    @ExceptionHandler(NoSpotAvailableException.class)
    public ResponseEntity<ApiResponse<Void>> handleNoSpotAvailable(
            NoSpotAvailableException ex) {

        log.warn("Sem vagas disponíveis: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Ticket não encontrado
    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleTicketNotFound(
            TicketNotFoundException ex) {

        log.warn("Ticket não encontrado: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Estado ilegal (vaga já ocupada, ticket já encerrado)
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalState(
            IllegalStateException ex) {

        log.warn("Estado ilegal: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Argumento inválido (horas negativas, matrícula vazia)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(
            IllegalArgumentException ex) {

        log.warn("Argumento inválido: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Fallback — erros inesperados (nunca expõe detalhes internos)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception ex) {

        log.error("Erro inesperado: ", ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(
                    "Ocorreu um erro interno. Por favor contacte o suporte."
                ));
    }
}