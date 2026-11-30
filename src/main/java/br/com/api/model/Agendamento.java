package br.com.api.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_agendamentos")
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column (nullable = false)
    private Long id;

    @Column (nullable = false)
    private Long profissionalId;

    @Column (nullable = false)
    private Long pacienteId;

    @Column (nullable = false)
    private LocalDate data;

    @Column (nullable = false)
    private String horario;

    @Column (nullable = false)
    private String status;

    public Agendamento() {
    }

    public Agendamento(Long id, Long profissionalId, Long pacienteid, LocalDate data, String horario, String status) {
        this.id = id;
        this.profissionalId = profissionalId;
        this.pacienteId = pacienteid;
        this.data = data;
        this.horario = horario;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProfissionalId() {
        return profissionalId;
    }

    public void setProfissionalId(Long profissionalId) {
        this.profissionalId = profissionalId;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
