package br.com.sistemaautomotivo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ModeloRequest(
        @NotBlank(message = "O nome do modelo é obrigatório") String nome,
        @NotNull(message = "A marca é obrigatória") Long marcaId) {}
