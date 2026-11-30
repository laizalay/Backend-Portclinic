package br.com.api.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_agendamentos")
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Long profissionalId;
    private Long pacienteid;
    private LocalDate data;
    private String horario;
    private String status;

    public Agendamento() {
    }

    public Agendamento(long id, Long profissionalId, Long pacienteid, LocalDate data, String horario, String status) {
        this.id = id;
        this.profissionalId = profissionalId;
        this.pacienteid = pacienteid;
        this.data = data;
        this.horario = horario;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getProfissionalId() {
        return profissionalId;
    }

    public void setProfissionalId(Long profissionalId) {
        this.profissionalId = profissionalId;
    }

    public Long getPacienteid() {
        return pacienteid;
    }

    public void setPacienteid(Long pacienteid) {
        this.pacienteid = pacienteid;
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
