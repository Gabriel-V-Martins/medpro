package com.medpro.medpro.service.validacao;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(20)
public class DuracaoDaConsulta implements ValidadorAgendamento {
    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        var fim = dados.data().plus(DadosValidacaoAgendamento.DURACAO);
        if (!fim.toLocalDate().equals(dados.data().toLocalDate())
                || fim.toLocalTime().isAfter(DadosValidacaoAgendamento.FECHAMENTO)) {
            throw new IllegalArgumentException("A consulta de uma hora deve terminar até as 19h.");
        }
    }
}
