package com.medpro.medpro.model.entity;

import com.medpro.medpro.model.dto.DadosAtualizacaoEndereco;
import com.medpro.medpro.model.dto.DadosEndereco;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
public class Endereco {
    private String logradouro;
    private String bairro;
    private String cep;
    private String cidade;
    private String uf;
    private String numero;
    private String complemento;

    public Endereco(DadosEndereco dados) {
        logradouro = dados.logradouro();
        bairro = dados.bairro();
        cep = dados.cep();
        cidade = dados.cidade();
        uf = dados.uf();
        numero = dados.numero();
        complemento = dados.complemento();
    }

    public void atualizar(DadosAtualizacaoEndereco dados) {
        if (dados.logradouro() != null) {
            logradouro = dados.logradouro();
        }
        if (dados.bairro() != null) {
            bairro = dados.bairro();
        }
        if (dados.cep() != null) {
            cep = dados.cep();
        }
        if (dados.cidade() != null) {
            cidade = dados.cidade();
        }
        if (dados.uf() != null) {
            uf = dados.uf();
        }
        if (dados.numero() != null) {
            numero = dados.numero();
        }
        if (dados.complemento() != null) {
            complemento = dados.complemento();
        }
    }
}
