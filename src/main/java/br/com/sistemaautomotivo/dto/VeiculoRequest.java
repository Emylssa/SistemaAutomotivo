package br.com.sistemaautomotivo.dto;

import br.com.sistemaautomotivo.entity.StatusVeiculo;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record VeiculoRequest(
        @NotNull(message = "O modelo é obrigatório") Long modeloId,
        @NotNull @Min(1900) @Max(2100) Integer ano,
        @NotBlank String cor,
        @NotNull @DecimalMin(value = "0.01") BigDecimal preco,
        @NotNull @PositiveOrZero Integer quilometragem,
        @NotNull StatusVeiculo status) {}
