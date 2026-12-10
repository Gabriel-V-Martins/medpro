package com.medpro.medpro.model.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosAtualizacaoEndereco(
        @Pattern(regexp = ".*\\S.*") @Size(max = 100) String logradouro,
        @Pattern(regexp = ".*\\S.*") @Size(max = 100) String bairro,
        @Pattern(regexp = "[0-9]{8}") String cep,
        @Pattern(regexp = ".*\\S.*") @Size(max = 100) String cidade,
        @Pattern(regexp = "[A-Z]{2}") String uf,
        @Size(max = 20) String numero,
        @Size(max = 100) String complemento) {
}
