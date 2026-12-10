package com.medpro.medpro.service.validacao;

import com.medpro.medpro.repository.ConsultaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(60)
@RequiredArgsConstructor
public class ConsultaPorDia implements ValidadorAgendamento {
    private final ConsultaRepository consultas;

    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        var inicio = dados.data().toLocalDate().atStartOfDay();
        if (consultas.existsByPacienteIdAndMotivoCancelamentoIsNullAndDataGreaterThanEqualAndDataLessThan(
                dados.paciente().getId(), inicio, inicio.plusDays(1))) {
            throw new IllegalArgumentException("O paciente já tem uma consulta nesse dia.");
        }
    }
}
