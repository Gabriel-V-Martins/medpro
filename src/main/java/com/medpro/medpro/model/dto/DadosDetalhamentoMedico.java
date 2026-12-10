package com.medpro.medpro.model.dto;

import com.medpro.medpro.enums.Especialidade;
import com.medpro.medpro.model.entity.Medico;

public record DadosDetalhamentoMedico(Long id, String nome, String email, String telefone, String crm, Especialidade especialidade, DadosEndereco endereco) {
    public DadosDetalhamentoMedico(Medico entity) {
        this(entity.getId(), entity.getNome(), entity.getEmail(), entity.getTelefone(), entity.getCrm(), entity.getEspecialidade(),
                new DadosEndereco(entity.getEndereco().getLogradouro(),
                        entity.getEndereco().getBairro(),
                        entity.getEndereco().getCep(),
                        entity.getEndereco().getCidade(),
                        entity.getEndereco().getUf(),
                        entity.getEndereco().getNumero(),
                        entity.getEndereco().getComplemento()));
    }
}
