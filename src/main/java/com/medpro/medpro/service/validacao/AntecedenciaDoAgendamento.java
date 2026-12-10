package com.medpro.medpro.service.validacao;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Order(30)
public class AntecedenciaDoAgendamento implements ValidadorAgendamento {
    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        var horarioMinimo = LocalDateTime.now(DadosValidacaoAgendamento.FUSO_CLINICA).plusMinutes(30);
        if (dados.data().isBefore(horarioMinimo)) {
            throw new IllegalArgumentException("O agendamento exige antecedência mínima de 30 minutos.");
        }
    }
}
