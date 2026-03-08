package com.dev.dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidade que representa um item do Cronograma/Agenda.
 */
@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    private Tipo tipo = Tipo.ESTUDO;

    @Column(nullable = false)
    private Boolean concluido = false;

    public enum Tipo {
        ESTUDO, REVISAO, PROJETO, LEITURA, EXERCICIO, OUTRO
    }

    // ========== Construtores ==========

    public Agendamento() {}

    // ========== Getters e Setters ==========

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public Boolean getConcluido() { return concluido; }
    public void setConcluido(Boolean concluido) { this.concluido = concluido; }
}
