package com.medpro.medpro.model.dto;

import com.medpro.medpro.model.entity.Paciente;

public record DadosDetalhamentoPaciente(Long id, String nome, String email, String telefone, String cpf, DadosEndereco endereco) {
    public DadosDetalhamentoPaciente(Paciente entity) {
        this(entity.getId(), entity.getNome(), entity.getEmail(), entity.getTelefone(), entity.getCpf(),
                new DadosEndereco(entity.getEndereco().getLogradouro(),
                        entity.getEndereco().getBairro(),
                        entity.getEndereco().getCep(),
                        entity.getEndereco().getCidade(),
                        entity.getEndereco().getUf(),
                        entity.getEndereco().getNumero(),
                        entity.getEndereco().getComplemento()));
    }
}
