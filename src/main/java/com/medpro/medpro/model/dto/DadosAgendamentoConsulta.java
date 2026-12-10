package com.medpro.medpro.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

public record DadosAgendamentoConsulta(@Positive Long idMedico, @NotNull @Positive Long idPaciente,
                                       @NotNull LocalDateTime data) {
}
