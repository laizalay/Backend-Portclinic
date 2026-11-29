package br.com.api.repository;

import br.com.api.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    // existe no banco algum agendamento para este profissional, nesta data, horário e com status 'AGENDADO' ?"
    boolean existsByProfissionalIdAndDataAndHorarioAndStatus(
            Long profissionalId,
            LocalDate data,
            String horario,
            String status
    );
}