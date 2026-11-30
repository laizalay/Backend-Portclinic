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
}
