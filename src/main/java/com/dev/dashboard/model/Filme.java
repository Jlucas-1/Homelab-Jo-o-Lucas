package com.dev.dashboard.model;

import jakarta.persistence.*;

/**
 * Entidade que representa um Filme na lista para assistir.
 */
@Entity
@Table(name = "filmes")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    private String genero;

    private String plataforma; // Netflix, Prime, etc.

    @Enumerated(EnumType.STRING)
    private Status status = Status.QUERO_VER;

    private Integer nota; // 1 a 5 estrelas

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    public enum Status {
        QUERO_VER, ASSISTINDO, ASSISTIDO, PAUSADO
    }

    // ========== Construtores ==========

    public Filme() {}

    // ========== Getters e Setters ==========

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
