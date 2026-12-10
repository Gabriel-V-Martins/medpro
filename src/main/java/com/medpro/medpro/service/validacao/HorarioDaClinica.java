package com.medpro.medpro.service.validacao;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

@Component
@Order(10)
public class HorarioDaClinica implements ValidadorAgendamento {
    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        var data = dados.data();
        if (data.getDayOfWeek() == DayOfWeek.SUNDAY
                || data.toLocalTime().isBefore(DadosValidacaoAgendamento.ABERTURA)
                || !data.toLocalTime().isBefore(DadosValidacaoAgendamento.FECHAMENTO)) {
            throw new IllegalArgumentException("A clínica funciona de segunda a sábado, das 07h às 19h.");
        }
    }
}
