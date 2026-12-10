package com.medpro.medpro.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record DadosCadastroPaciente(
        @NotBlank @Size(max = 100) String nome,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(max = 20) String telefone,
        @NotBlank @Pattern(regexp = "[0-9]{11}") String cpf,
        @NotNull @Valid DadosEndereco endereco) {
}
