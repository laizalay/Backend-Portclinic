package br.com.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_profissionais")

public class Profissional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column (unique = true, nullable = false)
    private String crm;
    private String especialidade;
    private String telefone;

    public Profissional() {

    }

    public Profissional(String nome, Long id, String crm, String especialidade, String telefone) {
        this.nome = nome;
        this.id = id;
        this.crm = crm;
        this.especialidade = especialidade;
        this.telefone = telefone;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}

