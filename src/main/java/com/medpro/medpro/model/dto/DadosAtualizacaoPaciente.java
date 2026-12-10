package com.medpro.medpro.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DadosAtualizacaoPaciente(
        @NotNull @Positive Long id,
        @Pattern(regexp = ".*\\S.*") @Size(max = 100) String nome,
        @Pattern(regexp = ".*\\S.*") @Size(max = 20) String telefone,
        @Valid DadosAtualizacaoEndereco endereco) {
}
