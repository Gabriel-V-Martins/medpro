package com.medpro.medpro.model.entity;

import com.medpro.medpro.enums.Especialidade;
import com.medpro.medpro.model.dto.DadosAtualizacaoMedico;
import com.medpro.medpro.model.dto.DadosCadastroMedico;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "medicos")
@Getter
@NoArgsConstructor
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;
    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;
    @Embedded
    private Endereco endereco;
    private boolean ativo;

    public Medico(DadosCadastroMedico dados) {
        nome = dados.nome();
        email = dados.email();
        telefone = dados.telefone();
        crm = dados.crm();
        especialidade = dados.especialidade();
        endereco = new Endereco(dados.endereco());
        ativo = true;
    }

    public void atualizar(DadosAtualizacaoMedico dados) {
        if (dados.nome() != null) {
            nome = dados.nome();
        }
        if (dados.telefone() != null) {
            telefone = dados.telefone();
        }
        if (dados.endereco() != null) {
            endereco.atualizar(dados.endereco());
        }
    }

    public void inativar() {
        ativo = false;
    }
}
