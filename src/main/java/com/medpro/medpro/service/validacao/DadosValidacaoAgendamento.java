package com.medpro.medpro.service.validacao;

import com.medpro.medpro.model.entity.Medico;
import com.medpro.medpro.model.entity.Paciente;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

public record DadosValidacaoAgendamento(LocalDateTime data, Paciente paciente, Medico medico) {
    public static final ZoneId FUSO_CLINICA = ZoneId.of("America/Sao_Paulo");
    public static final LocalTime ABERTURA = LocalTime.of(7, 0);
    public static final LocalTime FECHAMENTO = LocalTime.of(19, 0);
    public static final Duration DURACAO = Duration.ofHours(1);
}
