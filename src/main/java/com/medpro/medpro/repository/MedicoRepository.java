package com.medpro.medpro.repository;

import com.medpro.medpro.model.entity.Medico;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
    Page<Medico> findAllByAtivoTrue(Pageable paginacao);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from Medico e where e.id = :id")
    Optional<Medico> buscarParaAlteracao(Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select m from Medico m where m.ativo = true order by m.id")
    java.util.List<Medico> listarAtivosParaAgendamento();
}

