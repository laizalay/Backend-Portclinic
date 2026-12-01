package br.com.api.repository;

import br.com.api.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    // existe no banco algum agendamento para este profissional, nesta data, hora e com status 'AGENDADO' ?"
    // "ProfissionalId" agora é lido como profissional.id (o id do objeto Profissional)
    boolean existsByProfissionalIdAndDataAndHoraAndStatus(
            Long profissionalId,
            LocalDate data,
            String hora,
            String status
    );
}