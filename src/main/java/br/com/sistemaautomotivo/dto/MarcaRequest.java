package br.com.sistemaautomotivo.dto;

import jakarta.validation.constraints.NotBlank;

public record MarcaRequest(@NotBlank(message = "O nome da marca é obrigatório") String nome) {}
