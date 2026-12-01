package br.com.api.service;

import br.com.api.model.Agendamento;
import br.com.api.model.Paciente;
import br.com.api.model.Profissional;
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
        // 0- o front manda os objetos paciente e profissional, cada um com o seu id
        if (agendamento.getProfissional() == null || agendamento.getProfissional().getId() == null
                || agendamento.getPaciente() == null || agendamento.getPaciente().getId() == null) {
            throw new RuntimeException("Informe o paciente e o profissional do agendamento.");
        }
        Long profissionalId = agendamento.getProfissional().getId();
        Long pacienteId = agendamento.getPaciente().getId();

        // 1- valida se o profissional existe (e busca os dados completos dele no banco)
        Profissional profissional = profissionalRepository.findById(profissionalId)
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado com o ID: " + profissionalId));

        // 2- valida se o paciente existe (e busca os dados completos dele no banco)
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado com o ID: " + pacienteId));

        // 3- aqui é pra não dar conflito de horário
        boolean horarioOcupado = agendamentoRepository.existsByProfissionalIdAndDataAndHoraAndStatus(
                profissionalId, agendamento.getData(), agendamento.getHora(), "AGENDADO");
        if (horarioOcupado) {
            throw new
            RuntimeException("Horário indisponível! O profissional possui consulta marcada para esta data e horário.");
        }

        // 4- liga o agendamento aos dados do banco, define o status para AGENDADO e salva
        agendamento.setProfissional(profissional);
        agendamento.setPaciente(paciente);
        agendamento.setStatus("AGENDADO");
        return agendamentoRepository.save(agendamento);
    }

    public Agendamento cancelar(Long id) {
        Agendamento agendamento = listarPorId(id);
        agendamento.setStatus("CANCELADO");
        return agendamentoRepository.save(agendamento);
    }
}
