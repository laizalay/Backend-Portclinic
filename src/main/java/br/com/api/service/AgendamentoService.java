package br.com.api.service;

import br.com.api.model.Agendamento;
import br.com.api.repository.AgendamentoRepository;
import br.com.api.repository.PacienteRepository;
import br.com.api.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamentoService {
    private final AgendamentoRepository agendamentoRepository;
    private final ProfissionalRepository profissionalRepository;
    private final PacienteRepository pacienteRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, ProfissionalRepository
            profissionalRepository, PacienteRepository pacienteRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.profissionalRepository = profissionalRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public List<Agendamento> listar() {
        return agendamentoRepository.findAll();
    }

    public Agendamento listarPorId(Long id) {
        return agendamentoRepository.findById(id).orElseThrow(() -> new RuntimeException
                ("Agendamento não encontrado com o id: " + id));
    }

    public Agendamento cadastrar(Agendamento agendamento) {
        // 1- valida se o profissional existe
        if (!profissionalRepository.existsById(agendamento.getProfissionalId())) {
            throw new RuntimeException("Profissional não encontrado com o ID: " + agendamento.getProfissionalId());
        }

        // 2- valida se o paciente existe
        if (!pacienteRepository.existsById(agendamento.getPacienteid())) {
            throw new RuntimeException("Paciente não encontrado com o ID: " + agendamento.getPacienteid());
        }

        // 3- aqui é pra não dar conflito de horário
        boolean horarioOcupado = agendamentoRepository.existsByProfissionalIdAndDataAndHorarioAndStatus(
                agendamento.getProfissionalId(), agendamento.getData(), agendamento.getHorario(), "AGENDADO");
        if (horarioOcupado) {
            throw new
            RuntimeException("Horário indisponível! O profissional possui consulta marcada para esta data e horário.");
        }

        // 4- define o status para AGENDADO e salva
        agendamento.setStatus("AGENDADO");
        return agendamentoRepository.save(agendamento);
    }

    public Agendamento cancelar(Long id) {
        Agendamento agendamento = listarPorId(id);
        agendamento.setStatus("CANCELADO");
        return agendamentoRepository.save(agendamento);
    }
}
