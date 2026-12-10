package com.medpro.medpro.service.validacao;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(40)
public class PacienteAtivo implements ValidadorAgendamento {
    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        if (!dados.paciente().isAtivo()) {
            throw new IllegalArgumentException("O paciente está inativo.");
        }
    }
}
