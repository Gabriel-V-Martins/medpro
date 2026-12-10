package com.medpro.medpro.repository;

import com.medpro.medpro.model.entity.Paciente;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Page<Paciente> findAllByAtivoTrue(Pageable paginacao);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from Paciente e where e.id = :id")
    Optional<Paciente> buscarParaAlteracao(Long id);
}
