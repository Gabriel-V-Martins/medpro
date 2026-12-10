package com.medpro.medpro.service;

import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;
import com.medpro.medpro.model.dto.DadosDetalhamentoConsulta;
import com.medpro.medpro.model.entity.Consulta;
import com.medpro.medpro.model.entity.Medico;
import com.medpro.medpro.repository.ConsultaRepository;
import com.medpro.medpro.repository.MedicoRepository;
import com.medpro.medpro.repository.PacienteRepository;
import com.medpro.medpro.service.validacao.DadosValidacaoAgendamento;
import com.medpro.medpro.service.validacao.DisponibilidadeDoMedico;
import com.medpro.medpro.service.validacao.ValidadorAgendamento;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AgendaDeConsultas {
    private final ConsultaRepository consultas;
    private final MedicoRepository medicos;
    private final PacienteRepository pacientes;
    private final List<ValidadorAgendamento> validadores;
    private final DisponibilidadeDoMedico disponibilidade;

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public DadosDetalhamentoConsulta agendar(DadosAgendamentoConsulta dados) {
        var data = dados.data().truncatedTo(ChronoUnit.MICROS);
        var paciente = pacientes.buscarParaAlteracao(dados.idPaciente()).orElseThrow(EntityNotFoundException::new);
        var medico = escolherMedico(dados.idMedico(), data);
        var agendamento = new DadosValidacaoAgendamento(data, paciente, medico);
        validadores.forEach(validador -> validador.validar(agendamento));
        return new DadosDetalhamentoConsulta(consultas.save(new Consulta(medico, paciente, data)));
    }

    @Transactional(readOnly = true)
    public Page<DadosDetalhamentoConsulta> listar(Pageable paginacao) {
        return consultas.findAll(paginacao).map(DadosDetalhamentoConsulta::new);
    }

    @Transactional(readOnly = true)
    public DadosDetalhamentoConsulta detalhar(Long id) {
        return consultas.findById(id).map(DadosDetalhamentoConsulta::new)
                .orElseThrow(EntityNotFoundException::new);
    }

    @Transactional
    public void cancelar(DadosCancelamentoConsulta dados) {
        var consulta = consultas.buscarParaAlteracao(dados.idConsulta()).orElseThrow(EntityNotFoundException::new);
        if (consulta.getData().isBefore(LocalDateTime.now(DadosValidacaoAgendamento.FUSO_CLINICA).plusHours(24))) {
            throw new IllegalArgumentException("O cancelamento exige antecedência mínima de 24 horas.");
        }
        consulta.cancelar(dados.motivo());
    }

    private Medico escolherMedico(Long idMedico, LocalDateTime data) {
        if (idMedico != null) {
            return medicos.buscarParaAlteracao(idMedico).orElseThrow(EntityNotFoundException::new);
        }

        var ativos = medicos.listarAtivosParaAgendamento();
        var ocupados = disponibilidade.medicosOcupados(data);
        var disponiveis = ativos.stream().filter(medico -> !ocupados.contains(medico.getId())).toList();
        if (disponiveis.isEmpty()) {
            throw new IllegalArgumentException("Nenhum médico está disponível nesse horário.");
        }
        return disponiveis.get(ThreadLocalRandom.current().nextInt(disponiveis.size()));
    }
}
