package com.medpro.medpro.repository;

import com.medpro.medpro.model.entity.Consulta;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    boolean existsByPacienteIdAndMotivoCancelamentoIsNullAndDataGreaterThanEqualAndDataLessThan(
            Long pacienteId, LocalDateTime inicio, LocalDateTime fim);

    @Query("""
            select distinct c.medico.id from Consulta c
            where c.motivoCancelamento is null and c.data > :inicio and c.data < :fim
            """)
    List<Long> listarMedicosOcupados(LocalDateTime inicio, LocalDateTime fim);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from Consulta c where c.id = :id")
    Optional<Consulta> buscarParaAlteracao(Long id);
}
