package com.medpro.medpro.model.dto;

import com.medpro.medpro.model.entity.Paciente;

public record DadosListagemPaciente(Long id, String nome, String email, String cpf) {
    public DadosListagemPaciente(Paciente entity) {
        this(entity.getId(), entity.getNome(), entity.getEmail(), entity.getCpf());
    }
}
