package com.statementlabs.parking.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Envelope padronizado para todas as respostas da API.
 *
 * Estrutura consistente:
 * {
 *   "success": true,
 *   "data": { ... },
 *   "error": null,
 *   "timestamp": "2024-01-01T12:00:00"
 * }
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Envelope padrão de resposta da API")
public record ApiResponse<T>(

        @Schema(description = "Indica se a operação foi bem sucedida")
        boolean success,

        @Schema(description = "Dados da resposta (presente em caso de sucesso)")
        T data,

        @Schema(description = "Mensagem de erro (presente em caso de falha)")
        String error,

        @Schema(description = "Timestamp da resposta")
        LocalDateTime timestamp

) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, null, LocalDateTime.now());
    }

    public static <T> ApiResponse<T> error(String errorMessage) {
        return new ApiResponse<>(false, null, errorMessage, LocalDateTime.now());
    }
}