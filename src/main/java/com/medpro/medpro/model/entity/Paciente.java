package com.medpro.medpro.model.entity;

import com.medpro.medpro.model.dto.DadosAtualizacaoPaciente;
import com.medpro.medpro.model.dto.DadosCadastroPaciente;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pacientes")
@Getter
@NoArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
    @Embedded
    private Endereco endereco;
    private boolean ativo;

    public Paciente(DadosCadastroPaciente dados) {
        nome = dados.nome();
        email = dados.email();
        telefone = dados.telefone();
        cpf = dados.cpf();
        endereco = new Endereco(dados.endereco());
        ativo = true;
    }

    public void atualizar(DadosAtualizacaoPaciente dados) {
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
