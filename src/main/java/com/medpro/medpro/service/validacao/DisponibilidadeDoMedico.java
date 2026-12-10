package com.medpro.medpro.service.validacao;

import com.medpro.medpro.repository.ConsultaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
@Order(70)
@RequiredArgsConstructor
public class DisponibilidadeDoMedico implements ValidadorAgendamento {
    private final ConsultaRepository consultas;

    @Override
    public void validar(DadosValidacaoAgendamento dados) {
        if (medicosOcupados(dados.data()).contains(dados.medico().getId())) {
            throw new IllegalArgumentException("O médico já tem uma consulta nesse horário.");
        }
    }

    public Set<Long> medicosOcupados(LocalDateTime data) {
        var duracao = DadosValidacaoAgendamento.DURACAO;
        return Set.copyOf(consultas.listarMedicosOcupados(data.minus(duracao), data.plus(duracao)));
    }
}
