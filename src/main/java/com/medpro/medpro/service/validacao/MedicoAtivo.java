package com.medpro.medpro.service.validacao;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(50)
public class MedicoAtivo implements ValidadorAgendamento {
    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        if (!dados.medico().isAtivo()) {
            throw new IllegalArgumentException("O médico está inativo.");
        }
    }
}
